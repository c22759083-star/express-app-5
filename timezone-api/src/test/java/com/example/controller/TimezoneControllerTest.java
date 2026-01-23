package com.example.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class TimezoneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetDayOfWeek_ValidTimezone() throws Exception {
        mockMvc.perform(get("/api/day")
                .param("timezone", "America/New_York"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.timezone").value("America/New_York"))
                .andExpect(jsonPath("$.day").isNotEmpty());
    }

    @Test
    public void testGetDayOfWeek_InvalidTimezone() throws Exception {
        mockMvc.perform(get("/api/day")
                .param("timezone", "Invalid/Timezone"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid timezone"));
    }

    @Test
    public void testGetDayOfWeek_NoTimezone() throws Exception {
        mockMvc.perform(get("/api/day"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("Internal server error"));
    }
}

