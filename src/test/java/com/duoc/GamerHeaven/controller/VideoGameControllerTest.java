package com.duoc.GamerHeaven.controller;

import com.duoc.GamerHeaven.model.VideoGame;
import com.duoc.GamerHeaven.service.VideoGameService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class VideoGameControllerTest {

    private MockMvc mockMvc;
    private VideoGameService service;

    @BeforeEach
    void setup() {
        service = Mockito.mock(VideoGameService.class);
        VideoGameController controller = new VideoGameController(service);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void listReturnsOk() throws Exception {
        when(service.listAll()).thenReturn(List.of(new VideoGame("X", 10, "PC", true)));
        mockMvc.perform(get("/api/videogames"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("X"));
    }
}

