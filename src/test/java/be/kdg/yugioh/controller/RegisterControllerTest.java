package be.kdg.yugioh.controller;

import be.kdg.yugioh.TestHelper;
import be.kdg.yugioh.repository.DuelistRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
class RegisterControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    @Autowired
    private DuelistRepository duelistRepository;

    @Test
    void register() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/register")
                .param("name", "Jane Doe")
                .param("email", "jane.doe@yugioh.com")
                .param("password", "jane123")
                .with(csrf()))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/login"))
            .andDo(MockMvcResultHandlers.print());

        final var duelist = duelistRepository.findByEmail("jane.doe@yugioh.com").orElseThrow();
        assertEquals("Jane Doe", duelist.getName());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanup();
    }
}
