package be.kdg.yugioh.repository;

import java.util.List;

import be.kdg.yugioh.TestHelper;
import be.kdg.yugioh.domain.Card;
import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.Duelist;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class DeckRepositoryTest {
    @Autowired
    private DeckRepository sut;
    @Autowired
    private DeckCardRepository deckCardRepository;
    @Autowired
    private DuelistRepository duelistRepository;
    @Autowired
    private TestHelper testHelper;

    @Test
    void amountOfDecks() {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        final long deckCount = sut.count();

        // Assert
        assertEquals(1, deckCount);
    }

    @Test
    void findSpecificDeck() {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        final Deck foundDeck = sut.findDeckWithDuelistAndCards(deck.getId()).orElseThrow();

        // Assert
        assertEquals(deck.getId(), foundDeck.getId());
        assertEquals("Magician Deck", foundDeck.getName());
        assertEquals("Spellcaster", foundDeck.getArchetype());
        assertEquals(duelist.getId(), foundDeck.getDuelist().getId());
    }

    @Test
    void findDecksForDuelist() {
        // Arrange
        final Duelist yugi = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Duelist kaiba = testHelper.duelist("Seto Kaiba", "kaiba@yugioh.com");
        testHelper.deck("Magician Deck", "Spellcaster", yugi);
        testHelper.deck("Dragon Deck", "Dragon", kaiba);

        // Act
        final List<Deck> yugiDecks = sut.findDecksWithCardsByDuelistId(yugi.getId());

        // Assert
        assertEquals(1, yugiDecks.size());
        assertEquals("Magician Deck", yugiDecks.getFirst().getName());
    }

    @Test
    void findByIdDoesNotEagerlyLoadDuelist() {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        final Deck foundDeck = sut.findById(deck.getId()).orElseThrow();

        // Assert
        assertThrows(LazyInitializationException.class, () -> foundDeck.getDuelist().getName());
    }

    @Test
    void findDeckWithDuelistAndCardsEagerlyLoadsDuelist() {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        final Deck foundDeck = sut.findDeckWithDuelistAndCards(deck.getId()).orElseThrow();

        // Assert
        assertEquals(duelist.getName(), foundDeck.getDuelist().getName());
    }

    @Test
    void deletingDeckDoesNotDeleteOwner() {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        sut.delete(deck);

        // Assert
        assertFalse(sut.existsById(deck.getId()));
        assertTrue(duelistRepository.existsById(duelist.getId()));
    }

    @Test
    void deletingDeckWithCardsFailsWhenDeckCardsStillExist() {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Card card = testHelper.card("Dark Magician");
        final Deck deck = testHelper.deckWithCard("Magician Deck", "Spellcaster", duelist, card);

        // Act & Assert
        assertThrows(DataIntegrityViolationException.class, () -> sut.delete(deck));
        assertTrue(sut.existsById(deck.getId()));
        assertEquals(1, deckCardRepository.count());
    }

    @Test
    void dontAllowDuelistsWithDuplicateEmail() {
        // Arrange
        testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Duelist duplicate = new Duelist();
        duplicate.setName("Impostor");
        duplicate.setEmail("yugi@yugioh.com");

        // Act
        final Executable action = () -> duelistRepository.save(duplicate);

        // Assert
        assertThrows(DataIntegrityViolationException.class, action);
    }

    @AfterEach
    void cleanupDecks() {
        testHelper.cleanup();
    }
}
