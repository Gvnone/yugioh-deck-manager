package be.kdg.yugioh;

import java.time.LocalDate;

import be.kdg.yugioh.domain.Attribute;
import be.kdg.yugioh.domain.Card;
import be.kdg.yugioh.domain.CardType;
import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.DeckCard;
import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.Rank;
import be.kdg.yugioh.domain.Role;
import be.kdg.yugioh.repository.CardRepository;
import be.kdg.yugioh.repository.DeckCardRepository;
import be.kdg.yugioh.repository.DeckRepository;
import be.kdg.yugioh.repository.DuelistRepository;
import org.springframework.stereotype.Component;

@Component
public class TestHelper {
    private final DuelistRepository duelistRepository;
    private final DeckRepository deckRepository;
    private final CardRepository cardRepository;
    private final DeckCardRepository deckCardRepository;

    public TestHelper(final DuelistRepository duelistRepository,
                      final DeckRepository deckRepository,
                      final CardRepository cardRepository,
                      final DeckCardRepository deckCardRepository) {
        this.duelistRepository = duelistRepository;
        this.deckRepository = deckRepository;
        this.cardRepository = cardRepository;
        this.deckCardRepository = deckCardRepository;
    }

    public Duelist duelist(final String name, final String email) {
        final Duelist duelist = new Duelist();
        duelist.setName(name);
        duelist.setEmail(email);
        duelist.setRole(Role.DUELIST);
        duelist.setTitle(Rank.Rookie);
        duelist.setBirthDate(LocalDate.of(2000, 1, 1));
        duelist.setWinRate(0.5);
        duelist.setImageUrl("/image/404.jpg");
        return duelistRepository.save(duelist);
    }

    public Duelist admin(final String name, final String email) {
        final Duelist admin = new Duelist();
        admin.setName(name);
        admin.setEmail(email);
        admin.setRole(Role.ADMIN);
        admin.setTitle(Rank.Creator);
        admin.setBirthDate(LocalDate.of(1970, 1, 1));
        admin.setWinRate(0.5);
        admin.setImageUrl("/image/404.jpg");
        return duelistRepository.save(admin);
    }

    public Deck deck(final String name, final String archetype, final Duelist duelist) {
        final Deck deck = new Deck();
        deck.setName(name);
        deck.setArchetype(archetype);
        deck.setCreatedOn(LocalDate.now());
        deck.setDuelist(duelist);
        return deckRepository.save(deck);
    }

    public Card card(final String name) {
        final Card card = new Card();
        card.setName(name);
        card.setAttack(100);
        card.setDefense(100);
        card.setLevel(1);
        card.setAttribute(Attribute.DARK);
        card.setFusionOrRitual(false);
        card.setReleaseDate(LocalDate.now());
        card.setImageUrl("/image/404.jpg");
        card.setCardType(CardType.NORMAL);
        return cardRepository.save(card);
    }

    public Deck deckWithCard(final String name, final String archetype, final Duelist duelist, final Card card) {
        final Deck deck = deck(name, archetype, duelist);
        final DeckCard deckCard = new DeckCard();
        deckCard.setDeck(deck);
        deckCard.setCard(card);
        deckCardRepository.save(deckCard);
        return deck;
    }

    public void cleanup() {
        deckCardRepository.deleteAll();
        deckRepository.deleteAll();
        cardRepository.deleteAll();
        duelistRepository.deleteAll();
    }
}
