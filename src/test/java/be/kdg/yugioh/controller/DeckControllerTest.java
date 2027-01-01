package be.kdg.yugioh.controller;

import be.kdg.yugioh.TestHelper;
import be.kdg.yugioh.controller.viewmodel.DeckViewModel;
import be.kdg.yugioh.controller.viewmodel.DecksViewModel;
import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.Duelist;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class DeckControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    private Duelist owner;

    @BeforeEach
    void seedOwner() {
        owner = testHelper.duelist("Duelist", "duelist@yugioh.com");
    }

    @Test
    void index() throws Exception {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        final ResultActions result = mockMvc
            .perform(MockMvcRequestBuilders.get("/decks"));

        // Assert
        result.andExpect(MockMvcResultMatchers.view().name("deck/index"))
            .andExpect(MockMvcResultMatchers.model().attribute("decks", instanceOf(DecksViewModel.class)))
            .andExpect(MockMvcResultMatchers.model().attribute("decks", hasProperty("amount", is(1))));

        result.andDo(MockMvcResultHandlers.print());

        final MvcResult mvcResult = result.andReturn();
        final DecksViewModel vm = (DecksViewModel) mvcResult.getModelAndView().getModel().get("decks");

        assertEquals(1, vm.getAmount());
        assertEquals("Magician Deck", vm.decks().getFirst().name());
    }

    @Test
    void details() throws Exception {
        // Arrange
        final Duelist duelist = testHelper.duelist("Yugi Muto", "yugi@yugioh.com");
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", duelist);

        // Act
        final MvcResult mvcResult = mockMvc
            .perform(MockMvcRequestBuilders.get("/decks/" + deck.getId()))
            .andExpect(MockMvcResultMatchers.view().name("deck/details"))
            .andExpect(MockMvcResultMatchers.model().attribute("deck", instanceOf(DeckViewModel.class)))
            .andReturn();

        // Assert
        final DeckViewModel vm = (DeckViewModel) mvcResult.getModelAndView().getModel().get("deck");
        assertEquals(deck.getId(), vm.id());
        assertEquals("Magician Deck", vm.name());
        assertEquals("Spellcaster", vm.archetype());
        assertEquals(duelist.getId(), vm.duelistId());
        assertFalse(vm.canModify());
    }

    @Test
    @WithUserDetails(value = "duelist@yugioh.com", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void detailsShowsCanModifyForOwner() throws Exception {
        // Arrange
        final Deck deck = testHelper.deck("Magician Deck", "Spellcaster", owner);

        // Act
        final MvcResult mvcResult = mockMvc
            .perform(MockMvcRequestBuilders.get("/decks/" + deck.getId()))
            .andExpect(MockMvcResultMatchers.view().name("deck/details"))
            .andExpect(MockMvcResultMatchers.model().attributeExists("deck"))
            .andReturn();

        // Assert
        final DeckViewModel vm = (DeckViewModel) mvcResult.getModelAndView().getModel().get("deck");
        assertTrue(vm.canModify());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanup();
    }
}
