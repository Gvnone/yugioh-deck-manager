package be.kdg.yugioh.service;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import be.kdg.yugioh.domain.Card;
import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.DeckCard;
import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.Role;
import be.kdg.yugioh.domain.exception.NotFoundException;
import be.kdg.yugioh.repository.CardRepository;
import be.kdg.yugioh.repository.DeckCardRepository;
import be.kdg.yugioh.repository.DeckRepository;
import be.kdg.yugioh.repository.DuelistRepository;
import be.kdg.yugioh.security.CustomUser;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class DeckService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DeckService.class);

    private final DeckRepository deckRepository;
    private final DeckCardRepository deckCardRepository;
    private final DuelistRepository duelistRepository;
    private final CardRepository cardRepository;

    public DeckService(final DeckRepository deckRepository,
                       final DeckCardRepository deckCardRepository,
                       final DuelistRepository duelistRepository,
                       final CardRepository cardRepository) {
        this.deckRepository = deckRepository;
        this.deckCardRepository = deckCardRepository;
        this.duelistRepository = duelistRepository;
        this.cardRepository = cardRepository;
    }

    public List<Deck> getAll() {
        return deckRepository.findDecksWithDuelistAndCards();
    }

    public Deck getById(final int id) {
        return deckRepository.findDeckWithDuelistAndCards(id).orElseThrow(() -> NotFoundException.forDeck(id));
    }

    @Cacheable(cacheNames = "searchDecks")
    public List<Deck> search(final String query) {
        LOGGER.info("Searching for {}", query);
        return deckRepository.searchDecksByNameContainingIgnoreCase(query);
    }

    public List<Card> getCards(final int id) {
        return deckRepository.findDeckWithDuelistAndCards(id)
            .orElseThrow(() -> NotFoundException.forDeck(id))
            .getDeckCards()
            .stream()
            .map(DeckCard::getCard)
            .toList();
    }

    @PreAuthorize("@deckService.canModify(principal.duelistId, #id)")
    @CacheEvict(cacheNames = "searchDecks", allEntries = true)
    public void remove(final int id) {
        final Deck deck = getById(id);
        deckCardRepository.deleteAll(deck.getDeckCards());
        deckRepository.deleteById(id);
    }

    @CacheEvict(cacheNames = "searchDecks", allEntries = true)
    public Deck add(final int duelistId, final String name, final String archetype) {
        return add(duelistId, name, archetype, List.of());
    }

    @CacheEvict(cacheNames = "searchDecks", allEntries = true)
    public Deck add(final int duelistId, final String name, final String archetype, final List<Integer> cardIds) {
        final Duelist duelist = duelistRepository.findById(duelistId)
            .orElseThrow(() -> NotFoundException.forDuelist(duelistId));
        final Deck deck = new Deck();
        deck.setName(name);
        deck.setArchetype(archetype);
        deck.setCreatedOn(LocalDate.now());
        deck.setDuelist(duelist);
        deckRepository.save(deck);
        for (final Integer cardId : cardIds) {
            final Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> NotFoundException.forCard(cardId));
            final DeckCard deckCard = new DeckCard();
            deckCard.setDeck(deck);
            deckCard.setCard(card);
            deckCardRepository.save(deckCard);
        }
        return deck;
    }

    public List<Deck> getDecksWithCardsForDuelist(final int duelistId) {
        return deckRepository.findDecksWithCardsByDuelistId(duelistId);
    }

    @PreAuthorize("@deckService.canModify(principal.duelistId, #id)")
    @CacheEvict(cacheNames = "searchDecks", allEntries = true)
    public Deck patch(final int id, final String name, final String archetype, final LocalDate createdOn) {
        final Deck deck = getById(id);
        if (name != null) {
            deck.setName(name);
        }
        if (archetype != null) {
            deck.setArchetype(archetype);
        }
        if (createdOn != null && currentUserIsAdmin()) {
            deck.setCreatedOn(createdOn);
        }
        return deck;
    }

    private boolean currentUserIsAdmin() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUser currentUser)) {
            return false;
        }
        return currentUser.isAdmin();
    }

    public boolean canModify(final int duelistId, final int id) {
        final Duelist duelist = duelistRepository.findById(duelistId)
            .orElseThrow(() -> NotFoundException.forDuelist(duelistId));
        if (duelist.getRole() == Role.ADMIN) {
            return true;
        }
        return getById(id).getDuelist().getId() == duelistId;
    }

    @Async
    @CacheEvict(cacheNames = "searchDecks", allEntries = true)
    public void importDecks(final InputStream inputStream) {
        final Scanner scanner = new Scanner(inputStream);
        while (scanner.hasNextLine()) {
            final String line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            if (line.startsWith("#")) {
                continue;
            }

            final String[] parts = line.split(";");
            if (parts.length != 3) {
                continue;
            }
            final String name = parts[0];
            final String archetype = parts[1];
            final int duelistId = Integer.parseInt(parts[2]);
            LOGGER.info("Adding deck {}", name);
            add(duelistId, name, archetype);
        }
    }
}
