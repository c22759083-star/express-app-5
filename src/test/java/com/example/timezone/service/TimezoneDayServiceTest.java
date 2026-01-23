package com.example.timezone.service;

import com.example.timezone.dto.DayResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TimezoneDayServiceTest {

    private final TimezoneDayService service = new TimezoneDayService();

    @Test
    @DisplayName("Should return valid day response for known timezone")
    void testGetDayOfWeek_ValidTimezone() {
        // Given
        String timezone = "America/New_York";
        
        // When
        DayResponse response = service.getDayOfWeek(timezone);
        
        // Then
        assertNotNull(response);
        assertEquals(timezone, response.getTimezone());
        assertNotNull(response.getDay());
        assertFalse(response.getDay().isEmpty());
        assertTrue(response.getDay().matches("(Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday)"));
        assertNotNull(response.getDateTime());
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "Europe/London",
        "Asia/Tokyo", 
        "Australia/Sydney",
        "America/Los_Angeles",
        "Europe/Paris",
        "Asia/Kolkata"
    })
    @DisplayName("Should return valid day response for multiple known timezones")
    void testGetDayOfWeek_MultipleValidTimezones(String timezone) {
        // When
        DayResponse response = service.getDayOfWeek(timezone);
        
        // Then
        assertNotNull(response);
        assertEquals(timezone, response.getTimezone());
        assertNotNull(response.getDay());
        assertFalse(response.getDay().isEmpty());
        assertTrue(response.getDay().matches("(Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday)"));
        assertNotNull(response.getDateTime());
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for invalid timezone")
    void testGetDayOfWeek_InvalidTimezone() {
        // Given
        String invalidTimezone = "Invalid/Timezone";
        
        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> service.getDayOfWeek(invalidTimezone));
        
        assertTrue(exception.getMessage().contains("Invalid timezone"));
        assertTrue(exception.getMessage().contains(invalidTimezone));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for null timezone")
    void testGetDayOfWeek_NullTimezone() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> service.getDayOfWeek(null));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for empty timezone")
    void testGetDayOfWeek_EmptyTimezone() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> service.getDayOfWeek(""));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for blank timezone")
    void testGetDayOfWeek_BlankTimezone() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> service.getDayOfWeek("   "));
    }

    @Test
    @DisplayName("Should handle UTC timezone correctly")
    void testGetDayOfWeek_UTC() {
        // Given
        String timezone = "UTC";
        
        // When
        DayResponse response = service.getDayOfWeek(timezone);
        
        // Then
        assertNotNull(response);
        assertEquals(timezone, response.getTimezone());
        assertNotNull(response.getDay());
        assertNotNull(response.getDateTime());
        assertTrue(response.getDateTime().contains("UTC"));
    }
}
