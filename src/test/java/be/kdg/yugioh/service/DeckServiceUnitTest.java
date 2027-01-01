package be.kdg.yugioh.service;

import java.time.LocalDate;
import java.util.Optional;

import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.exception.NotFoundException;
import be.kdg.yugioh.repository.CardRepository;
import be.kdg.yugioh.repository.DeckCardRepository;
import be.kdg.yugioh.repository.DeckRepository;
import be.kdg.yugioh.repository.DuelistRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class DeckServiceUnitTest {
    private DeckService sut;
    private DeckRepository deckRepository;
    private DuelistRepository duelistRepository;

    @BeforeEach
    void setUp() {
        deckRepository = mock(DeckRepository.class);
        duelistRepository = mock(DuelistRepository.class);
        sut = new DeckService(
            deckRepository,
            mock(DeckCardRepository.class),
            duelistRepository,
            mock(CardRepository.class)
        );
    }

    @Test
    void patchUpdatesNameAndArchetype() {
        // Arrange
        final Deck deck = new Deck();
        deck.setName("Old name");
        deck.setArchetype("Old archetype");
        given(deckRepository.findDeckWithDuelistAndCards(6)).willReturn(Optional.of(deck));

        // Act
        sut.patch(6, "Blue-Eyes", "Dragon", null);

        // Assert
        assertEquals("Blue-Eyes", deck.getName());
        assertEquals("Dragon", deck.getArchetype());
        verify(deckRepository).findDeckWithDuelistAndCards(6);
    }

    @Test
    void patchLeavesUnmentionedFieldsUntouched() {
        // Arrange
        final Deck deck = new Deck();
        deck.setName("Magician Deck");
        deck.setArchetype("Spellcaster");
        given(deckRepository.findDeckWithDuelistAndCards(3)).willReturn(Optional.of(deck));

        // Act
        sut.patch(3, "Dark Magician", null, null);

        // Assert
        assertEquals("Dark Magician", deck.getName());
        assertEquals("Spellcaster", deck.getArchetype());
    }

    @Test
    void patchThrowsWhenDeckNotFound() {
        // Arrange
        given(deckRepository.findDeckWithDuelistAndCards(999)).willReturn(Optional.empty());

        // Act & Assert
        assertThrows(NotFoundException.class, () -> sut.patch(999, "Name", "Archetype", null));
        verify(deckRepository).findDeckWithDuelistAndCards(999);
    }

    @Test
    void addCreatesDeckForExistingDuelist() {
        // Arrange
        final Duelist duelist = new Duelist();
        duelist.setId(8);
        given(duelistRepository.findById(8)).willReturn(Optional.of(duelist));

        // Act
        final Deck deck = sut.add(8, "Magician Deck", "Spellcaster");

        // Assert
        assertEquals("Magician Deck", deck.getName());
        assertEquals("Spellcaster", deck.getArchetype());
        assertEquals(duelist, deck.getDuelist());
        assertEquals(LocalDate.now(), deck.getCreatedOn());

        final ArgumentCaptor<Deck> savedDeck = ArgumentCaptor.forClass(Deck.class);
        verify(deckRepository).save(savedDeck.capture());
        assertEquals("Magician Deck", savedDeck.getValue().getName());
        assertEquals("Spellcaster", savedDeck.getValue().getArchetype());
        verify(duelistRepository).findById(8);
    }

    @Test
    void addThrowsWhenDuelistNotFound() {
        // Arrange
        given(duelistRepository.findById(42)).willReturn(Optional.empty());

        // Act & Assert
        assertThrows(NotFoundException.class, () -> sut.add(42, "Magician Deck", "Spellcaster"));
        verify(duelistRepository).findById(42);
    }
}
