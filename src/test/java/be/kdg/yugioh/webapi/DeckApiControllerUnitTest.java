package be.kdg.yugioh.webapi;

import java.time.LocalDate;

import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.exception.NotFoundException;
import be.kdg.yugioh.service.DeckService;
import be.kdg.yugioh.webapi.dto.PatchDeckDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@SpringBootTest
@ActiveProfiles("test")
class DeckApiControllerUnitTest {
    @Autowired
    private DeckApiController sut;
    @MockitoBean
    private DeckService deckService;

    @Test
    void patchUpdatesDeckAndReturnsOk() {
        // Arrange
        final PatchDeckDto patchDeckDto = new PatchDeckDto("Blue-Eyes", "Dragon", null);
        given(deckService.patch(6, "Blue-Eyes", "Dragon", null))
            .willAnswer(invocation -> {
                final Deck deck = new Deck();
                deck.setId(6);
                deck.setName("Blue-Eyes");
                deck.setArchetype("Dragon");
                deck.setDuelist(new Duelist());
                return deck;
            });

        // Act
        final var response = sut.patch(6, patchDeckDto);

        // Assert
        verify(deckService).patch(6, "Blue-Eyes", "Dragon", null);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Blue-Eyes", response.getBody().name());
        assertEquals("Dragon", response.getBody().archetype());
    }

    @Test
    void patchPassesPartialUpdateToService() {
        // Arrange
        final LocalDate createdOn = LocalDate.of(2020, 1, 15);
        final PatchDeckDto patchDeckDto = new PatchDeckDto(null, "Warrior", createdOn);
        given(deckService.patch(12, null, "Warrior", createdOn))
            .willAnswer(invocation -> {
                final Deck deck = new Deck();
                deck.setId(12);
                deck.setName("Hero Deck");
                deck.setArchetype("Warrior");
                deck.setCreatedOn(createdOn);
                deck.setDuelist(new Duelist());
                return deck;
            });

        // Act
        final var response = sut.patch(12, patchDeckDto);

        // Assert
        verify(deckService).patch(12, null, "Warrior", createdOn);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Warrior", response.getBody().archetype());
        assertEquals(createdOn, response.getBody().createdOn());
    }

    @Test
    void patchPropagatesNotFoundException() {
        // Arrange
        final PatchDeckDto patchDeckDto = new PatchDeckDto("Renamed", null, null);
        given(deckService.patch(999, "Renamed", null, null))
            .willThrow(NotFoundException.forDeck(999));

        // Act & Assert
        assertThrows(NotFoundException.class, () -> sut.patch(999, patchDeckDto));
        verify(deckService).patch(999, "Renamed", null, null);
    }
}
