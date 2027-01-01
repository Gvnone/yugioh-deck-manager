package be.kdg.yugioh.domain;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class DeckCardId implements Serializable {
    @Column(name = "deck_id")
    private Integer deckId;

    @Column(name = "card_id")
    private Integer cardId;

    public DeckCardId() {
    }

    public DeckCardId(final Integer deckId, final Integer cardId) {
        this.deckId = deckId;
        this.cardId = cardId;
    }

    public Integer getDeckId() {
        return deckId;
    }

    public void setDeckId(final Integer deckId) {
        this.deckId = deckId;
    }

    public Integer getCardId() {
        return cardId;
    }

    public void setCardId(final Integer cardId) {
        this.cardId = cardId;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final DeckCardId that = (DeckCardId) o;
        return Objects.equals(deckId, that.deckId) && Objects.equals(cardId, that.cardId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deckId, cardId);
    }
}
