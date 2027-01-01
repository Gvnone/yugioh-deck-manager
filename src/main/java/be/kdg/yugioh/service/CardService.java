package be.kdg.yugioh.service;

import java.time.LocalDate;
import java.util.List;

import be.kdg.yugioh.domain.Attribute;
import be.kdg.yugioh.domain.Card;
import be.kdg.yugioh.domain.CardType;
import be.kdg.yugioh.repository.CardRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CardService {
    private final CardRepository cardRepository;

    public CardService(final CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public List<Card> getAll() {
        return cardRepository.findAll();
    }

    public Card add(final String name,
                    final int attack,
                    final int defense,
                    final int level,
                    final Attribute attribute,
                    final CardType cardType,
                    final String artist,
                    final String imageUrl) {
        final Card card = new Card();
        card.setName(name);
        card.setAttack(attack);
        card.setDefense(defense);
        card.setLevel(level);
        card.setAttribute(attribute);
        card.setCardType(cardType);
        card.setArtist(artist == null || artist.isBlank() ? null : artist);
        card.setFusionOrRitual(cardType == CardType.SPECIAL);
        card.setReleaseDate(LocalDate.now());
        card.setImageUrl(imageUrl == null || imageUrl.isBlank() ? "/image/404.jpg" : imageUrl);
        return cardRepository.save(card);
    }
}
