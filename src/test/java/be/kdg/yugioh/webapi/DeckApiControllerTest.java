package be.kdg.yugioh.webapi;

import java.util.List;

import be.kdg.yugioh.TestHelper;
import be.kdg.yugioh.domain.Card;
import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.repository.DeckRepository;
import be.kdg.yugioh.webapi.dto.DeckDto;
import com.jayway.jsonpath.JsonPath;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
class DeckApiControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    @Autowired
    private DeckRepository deckRepository;

    private int duelistId;

    @BeforeEach
    void setUp() {
        duelistId = testHelper.admin("John Doe", "john.doe@yugioh.com")
            .getId();
    }

    @Test
    void searchDecks() throws Exception {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        final var result = mockMvc.perform(MockMvcRequestBuilders.get("/api/decks?query=Magician"));

        result.andExpect(status().isOk());

        final String jsonString = result.andReturn().getResponse().getContentAsString();

        // 3 examples of verifying JSON
        {
            // BAD! Relies on parameter order etc
            /*assertEquals("""
                    [{"id":1,"name":"Magician Deck","archetype":"Spellcaster",...}]""",
                jsonString);*/
        }
        {
            // Better... but lots of boilerplate
            final ObjectMapper objectMapper = new ObjectMapper();
            final List<DeckDto> decks = objectMapper.readValue(jsonString, new TypeReference<>() {
            });
            assertEquals(1, decks.size());
            assertEquals("Magician Deck", decks.getFirst().name());
            assertEquals("Spellcaster", decks.getFirst().archetype());
        }
        {
            // Best way: short & easy to understand
            result.andExpect(jsonPath("$", hasSize(1)));

            // 3 ways to do the same thing
            result.andExpect(jsonPath("$[0].name").value("Magician Deck"));
            result.andExpect(jsonPath("$[0].name", Matchers.equalTo("Magician Deck")));
            // Think: why does this use #contains instead of #equalTo?
            result.andExpect(jsonPath("$[*].name", Matchers.contains("Magician Deck")));
        }
    }

    @Test
    void getCards() throws Exception {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Card card = testHelper.card("Dark Magician");
        final int deckId = testHelper.deckWithCard("Magician Deck", "Spellcaster", duelist, card).getId();

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get("/api/decks/" + deckId + "/cards"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(1)))
            .andExpect(jsonPath("$[0].name").value("Dark Magician"));
    }

    @Test
    void getCardsOfUnknownDeck() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/decks/999/cards"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.detail").value("Deck #999 not found"));
    }

    @Test
    @WithUserDetails(value = "john.doe@yugioh.com", setupBefore =
        TestExecutionEvent.TEST_EXECUTION)
    void add() throws Exception {
        final var result = mockMvc.perform(MockMvcRequestBuilders.post("/api/decks")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "My new deck",
                        "archetype": "Dragon"
                    }
                    """))
            .andDo(print())
            .andExpect(jsonPath("$.id").isNumber())
            .andExpect(jsonPath("$.name").value("My new deck"))
            .andExpect(jsonPath("$.archetype").value("Dragon"))
            .andExpect(jsonPath("$.duelistId").value(duelistId));

        final String jsonString = result.andReturn().getResponse().getContentAsString();
        final int id = JsonPath.read(jsonString, "$.id");
        final Deck deck = deckRepository.findDeckWithDuelistAndCards(id)
            .orElseThrow();
        assertEquals("My new deck", deck.getName());
        assertEquals(duelistId, deck.getDuelist().getId());
    }

    @Test
    void addIfNotLoggedIn() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/api/decks")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "My new deck",
                        "archetype": "Dragon"
                    }
                    """))
            .andDo(print())
            .andExpect(status().isUnauthorized());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanup();
    }
}
