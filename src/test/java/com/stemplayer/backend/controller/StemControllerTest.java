package com.stemplayer.backend.controller;

import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StemController.class)
public class StemControllerTest {

@Autowired
private MockMvc mockMvc;

@Test
void shouldReturn202WhenUrlIsValid() throws Exception{
    String json = """
    {"url":
    "https://www.youtube.com/watch?v=dQw4w9WgXcQ"}
    """;

    mockMvc.perform(post("/api/stems/process")
    .contentType(MediaType.APPLICATION_JSON)
    .content(json))
    .andExpect(status().isAccepted());

    }

    @Test
void shouldReturn400WhenUrlIsInvalid() throws Exception{
    String json = """
    {"url":
    " invalid url"}
    """;

    mockMvc.perform(post("/api/stems/process")
    .contentType(MediaType.APPLICATION_JSON)
    .content(json))
    .andExpect(status().isBadRequest());

    }
}
