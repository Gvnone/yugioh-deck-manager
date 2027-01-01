package be.kdg.yugioh;

import java.util.Optional;

import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.exception.NotFoundException;
import be.kdg.yugioh.repository.DeckRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

class MockDemo {
    @Test
    void demoDefaultReturnValues() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        System.out.println(mock);
        System.out.println(
            mock.findDeckWithDuelistAndCards(8343843)
        );
        System.out.println(
            mock.findDecksWithDuelistAndCards()
        );
        System.out.println(mock.count());
        System.out.println(mock.getReferenceById(1));
    }

    @Test
    void setupReturnValueWithoutAnyArguments() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        System.out.println(mock.count());
        given(mock.count()).willReturn(10L);
        System.out.println(mock.count());
    }

    @Test
    void setupReturnValueWithWildcardArgument() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        final Deck toReturn = new Deck();
        toReturn.setName("Magician Deck");
        given(mock.findDeckWithDuelistAndCards(anyInt()))
            .willReturn(Optional.of(toReturn));
        System.out.println(mock.findDeckWithDuelistAndCards(7));
        System.out.println(mock.findDeckWithDuelistAndCards(8));
    }

    @Test
    void setupReturnValueWithSpecificArgument() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        final Deck toReturn = new Deck();
        toReturn.setName("Magician Deck");
        given(mock.findDeckWithDuelistAndCards(7))
            .willReturn(Optional.of(toReturn));
        System.out.println(mock.findDeckWithDuelistAndCards(7));
        System.out.println(mock.findDeckWithDuelistAndCards(8));
    }

    @Test
    void setupThrowingExceptions() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        given(mock.findDeckWithDuelistAndCards(1))
            .willThrow(NotFoundException.forDeck(1));

        assertThrows(NotFoundException.class, () -> {
            mock.findDeckWithDuelistAndCards(1);
        });
    }

    @Test
    void setupDynamicReturnValues() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);

        given(mock.findDeckWithDuelistAndCards(anyInt()))
            .willAnswer(invocation -> {
                final Deck toReturn = new Deck();
                toReturn.setId(invocation.getArgument(0));
                return Optional.of(toReturn);
            });

        for (int i = 0; i < 1000; ++i) {
            final Deck deck = mock.findDeckWithDuelistAndCards(i)
                .orElseThrow();
            assertEquals(i, deck.getId());
        }
    }

    @Test
    void verifyMethodIsCalledWithoutAnyArguments() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        mock.count();
        verify(mock).count();
    }

    @Test
    void verifyMethodIsCalledWithWildcardArgument() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        mock.deleteById(7);
        verify(mock).deleteById(anyInt());
    }

    @Test
    void verifyMethodIsCalledWithSpecificArgument() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        mock.deleteById(7);
        verify(mock).deleteById(7);
    }

    @Test
    void verifyMethodIsCalledWithSpecificComplexArgument() {
        final DeckRepository mock =
            Mockito.mock(DeckRepository.class);
        final Deck deck = new Deck();
        deck.setName("Yu-Gi-Oh");
        mock.save(deck);

        final ArgumentCaptor<Deck> passedDeck =
            ArgumentCaptor.forClass(Deck.class);
        verify(mock).save(passedDeck.capture());
        assertEquals("Yu-Gi-Oh", passedDeck.getValue()
            .getName());
    }
}
