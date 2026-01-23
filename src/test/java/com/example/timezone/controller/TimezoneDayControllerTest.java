package com.example.timezone.controller;

import com.example.timezone.dto.DayResponse;
import com.example.timezone.service.TimezoneDayService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TimezoneDayController.class)
class TimezoneDayControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TimezoneDayService timezoneDayService;

    @Test
    @DisplayName("Should return day of week for valid timezone")
    void testGetDayOfWeek_ValidTimezone() throws Exception {
        // Given
        String timezone = "America/New_York";
        DayResponse response = new DayResponse(timezone, "Monday", "2024-01-15 10:30:00 EST");
        when(timezoneDayService.getDayOfWeek(timezone)).thenReturn(response);

        // When & Then
        mockMvc.perform(get("/api/day")
                .param("timezone", timezone)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.timezone").value(timezone))
                .andExpect(jsonPath("$.day").value("Monday"))
                .andExpect(jsonPath("$.date_time").value("2024-01-15 10:30:00 EST"));

        verify(timezoneDayService, times(1)).getDayOfWeek(timezone);
    }

    @Test
    @DisplayName("Should return 400 Bad Request for invalid timezone")
    void testGetDayOfWeek_InvalidTimezone() throws Exception {
        // Given
        String invalidTimezone = "Invalid/Timezone";
        when(timezoneDayService.getDayOfWeek(invalidTimezone))
                .thenThrow(new IllegalArgumentException("Invalid timezone: " + invalidTimezone));

        // When & Then
        mockMvc.perform(get("/api/day")
                .param("timezone", invalidTimezone)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.error").value("Invalid timezone"))
                .andExpect(jsonPath("$.message").value("Invalid timezone: " + invalidTimezone))
                .andExpect(jsonPath("$.timestamp").exists());

        verify(timezoneDayService, times(1)).getDayOfWeek(invalidTimezone);
    }

    @Test
    @DisplayName("Should return 400 Bad Request for blank timezone parameter")
    void testGetDayOfWeek_BlankTimezone() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/day")
                .param("timezone", "")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        verify(timezoneDayService, never()).getDayOfWeek(anyString());
    }

    @Test
    @DisplayName("Should handle missing timezone parameter")
    void testGetDayOfWeek_MissingTimezone() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/day")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        verify(timezoneDayService, never()).getDayOfWeek(anyString());
    }

    @Test
    @DisplayName("Should handle multiple valid timezones")
    void testGetDayOfWeek_MultipleTimezones() throws Exception {
        // Given
        String[] timezones = {"Europe/London", "Asia/Tokyo", "Australia/Sydney"};
        
        for (String timezone : timezones) {
            DayResponse response = new DayResponse(timezone, "Tuesday", "2024-01-15 10:30:00 GMT");
            when(timezoneDayService.getDayOfWeek(timezone)).thenReturn(response);
        }

        // When & Then
        for (String timezone : timezones) {
            mockMvc.perform(get("/api/day")
                    .param("timezone", timezone)
                    .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.timezone").value(timezone))
                    .andExpect(jsonPath("$.day").value("Tuesday"));
        }

        verify(timezoneDayService, times(3)).getDayOfWeek(anyString());
    }

    @Test
    @DisplayName("Should handle UTC timezone")
    void testGetDayOfWeek_UTC() throws Exception {
        // Given
        String timezone = "UTC";
        DayResponse response = new DayResponse(timezone, "Wednesday", "2024-01-15 15:30:00 UTC");
        when(timezoneDayService.getDayOfWeek(timezone)).thenReturn(response);

        // When & Then
        mockMvc.perform(get("/api/day")
                .param("timezone", timezone)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.timezone").value("UTC"))
                .andExpect(jsonPath("$.day").value("Wednesday"));
    }
}
