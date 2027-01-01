package be.kdg.yugioh.domain.exception;

public class NotFoundException extends RuntimeException {
    private NotFoundException(final String message) {
        super(message);
    }

    public static NotFoundException forDuelist(final int duelistId) {
        return new NotFoundException("Duelist #" + duelistId + " not found");
    }

    public static NotFoundException forDeck(final int deckId) {
        return new NotFoundException("Deck #" + deckId + " not found");
    }

    public static NotFoundException forCard(final int cardId) {
        return new NotFoundException("Card #" + cardId + " not found");
    }

    public static NotFoundException forEmail(final String email) {
        return new NotFoundException("Duelist account not found for " + email);
    }
}
