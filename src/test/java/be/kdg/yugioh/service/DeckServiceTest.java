package be.kdg.yugioh.service;

import be.kdg.yugioh.TestHelper;
import be.kdg.yugioh.domain.Card;
import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.exception.NotFoundException;
import be.kdg.yugioh.repository.CardRepository;
import be.kdg.yugioh.repository.DeckCardRepository;
import be.kdg.yugioh.repository.DeckRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class DeckServiceTest {
    @Autowired
    private DeckRepository deckRepository;
    @Autowired
    private DeckCardRepository deckCardRepository;
    @Autowired
    private CardRepository cardRepository;
    @Autowired
    private DeckService sut;
    @Autowired
    private TestHelper testHelper;
    private Duelist duelist;

    @BeforeEach
    void testDuelist() {
        duelist = testHelper.duelist("Duelist", "duelist@yugioh.com");
        testHelper.admin("Admin", "admin@yugioh.com");
    }

    @Test
    void getDecks() {
        // Arrange
        testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        assertEquals(1, sut.getAll().size());
    }

    @Test
    void getDeck() {
        // Arrange
        final int deckId = testHelper.deck("Magician Deck", "Spellcaster", duelist).getId();

        // Act
        final Deck retrievedDeck = sut.getById(deckId);

        // Assert
        assertEquals(deckId, retrievedDeck.getId());
        assertEquals("Magician Deck", retrievedDeck.getName());
        assertEquals("Spellcaster", retrievedDeck.getArchetype());
        assertEquals(duelist.getId(), retrievedDeck.getDuelist().getId());
    }

    @Test
    void getDeckThatDoesNotExist() {
        // Act & Assert
        assertThrows(NotFoundException.class, () -> sut.getById(999));
    }

    @Test
    void getCards() {
        // Arrange
        final Card card = testHelper.card("Dark Magician");
        final int deckId = testHelper.deckWithCard("Magician Deck", "Spellcaster", duelist, card).getId();

        // Act
        final var cards = sut.getCards(deckId);

        // Assert
        assertEquals(1, cards.size());
        assertEquals("Dark Magician", cards.getFirst().getName());
    }

    @Test
    void getCardsOfDeckThatDoesNotExist() {
        // Act & Assert
        assertThrows(NotFoundException.class, () -> sut.getCards(999));
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void removeDeckThatWeOwn() {
        // Arrange
        final int deckId = testHelper.deck("Magician Deck", "Spellcaster", duelist).getId();

        // Act
        sut.remove(deckId);

        // Assert
        assertFalse(deckRepository.existsById(deckId));
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void removeDeckAlsoRemovesDeckCards() {
        // Arrange
        final Card card = testHelper.card("Dark Magician");
        final int deckId = testHelper.deckWithCard("Magician Deck", "Spellcaster", duelist, card).getId();
        assertEquals(1, deckCardRepository.count());

        // Act
        sut.remove(deckId);

        // Assert
        assertFalse(deckRepository.existsById(deckId));
        assertEquals(0, deckCardRepository.count());
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void removeDeckLeavesCardsIntact() {
        // Arrange
        final Card card = testHelper.card("Dark Magician");
        final int deckId = testHelper.deckWithCard("Magician Deck", "Spellcaster", duelist, card).getId();

        // Act
        sut.remove(deckId);

        // Assert
        assertFalse(deckRepository.existsById(deckId));
        assertTrue(cardRepository.existsById(card.getId()));
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void removeDeckThatWeDoNotOwn() {
        // Arrange
        final Duelist otherDuelist = testHelper.duelist("Other duelist", "other@yugioh.com");
        final int deckId = testHelper.deck("Dragon Deck", "Dragon", otherDuelist).getId();

        // Act & Assert
        assertThrows(AuthorizationDeniedException.class, () -> sut.remove(deckId));
    }

    @Test
    @WithUserDetails(value = "admin@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void anAdminCanRemoveAnyDeck() {
        // Arrange
        final int deckId = testHelper.deck("Magician Deck", "Spellcaster", duelist).getId();

        // Act
        sut.remove(deckId);

        // Assert
        assertFalse(deckRepository.existsById(deckId));
    }

    @Test
    void addForDuelistThatDoesNotExist() {
        // Act & Assert
        assertThrows(NotFoundException.class, () -> sut.add(999, "Magician Deck", "Spellcaster"));
    }

    @Test
    void add() {
        // Arrange
        final Duelist owner = testHelper.duelist("John Doe", "john@yugioh.com");

        // Act
        final int deckId = sut.add(owner.getId(), "Magician Deck", "Spellcaster").getId();

        // Assert
        final Deck createdDeck = deckRepository.findDeckWithDuelistAndCards(deckId).orElseThrow();
        assertEquals(deckId, createdDeck.getId());
        assertEquals("Magician Deck", createdDeck.getName());
        assertEquals("Spellcaster", createdDeck.getArchetype());
        assertEquals(owner.getId(), createdDeck.getDuelist().getId());
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void duelistCanPatchTheirOwnDecks() {
        // Arrange
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        sut.patch(deck.getId(), "Updated Magician Deck", null, null);

        // Assert
        final Deck patchedDeck = deckRepository.findById(deck.getId()).orElseThrow();
        assertEquals("Updated Magician Deck", patchedDeck.getName());
        assertEquals("Spellcaster", patchedDeck.getArchetype());
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void duelistCantPatchDecksTheyDoNotOwn() {
        // Arrange
        final Duelist otherDuelist = testHelper.duelist("Other duelist", "other@yugioh.com");
        final int deckId = testHelper.deck("Dragon Deck", "Dragon", otherDuelist).getId();

        // Act & Assert
        assertThrows(AuthorizationDeniedException.class, () ->
            sut.patch(deckId, "Updated Dragon Deck", null, null));
    }

    @Test
    @WithUserDetails(value = "admin@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void adminCanPatchAnything() {
        // Arrange
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        sut.patch(deck.getId(), "Updated Magician Deck", null, null);

        // Assert
        final Deck patchedDeck = deckRepository.findById(deck.getId()).orElseThrow();
        assertEquals("Updated Magician Deck", patchedDeck.getName());
        assertEquals("Spellcaster", patchedDeck.getArchetype());
    }

    @Test
    @WithUserDetails(value = "admin@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void adminCanPatchCreatedOn() {
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);
        final LocalDate newDate = LocalDate.of(2015, 6, 15);

        sut.patch(deck.getId(), null, null, newDate);

        final Deck patchedDeck = deckRepository.findById(deck.getId()).orElseThrow();
        assertEquals(newDate, patchedDeck.getCreatedOn());
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void duelistCannotPatchCreatedOn() {
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);
        final LocalDate originalDate = deck.getCreatedOn();
        final LocalDate attemptedDate = LocalDate.of(2010, 1, 1);

        sut.patch(deck.getId(), null, null, attemptedDate);

        final Deck patchedDeck = deckRepository.findById(deck.getId()).orElseThrow();
        assertEquals(originalDate, patchedDeck.getCreatedOn());
    }

    @AfterEach
    void cleanupDecks() {
        testHelper.cleanup();
    }
}
