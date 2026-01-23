package com.example.timezone.integration;

import com.example.timezone.TimezoneDayApiApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
                classes = TimezoneDayApiApplication.class)
class TimezoneDayApiIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testGetDayOfWeek_ValidTimezone() {
        // Given
        String timezone = "America/New_York";
        
        // When
        ResponseEntity<Map> response = restTemplate.getForEntity("/api/day?timezone=" + timezone, Map.class);
        
        // Then
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals(timezone, body.get("timezone"));
        assertNotNull(body.get("day"));
        assertTrue(body.get("day").toString().matches("(Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday)"));
        assertNotNull(body.get("date_time"));
    }

    @Test
    void testGetDayOfWeek_MultipleValidTimezones() {
        String[] timezones = {"Europe/London", "Asia/Tokyo", "Australia/Sydney", "UTC"};
        
        for (String timezone : timezones) {
            // When
            ResponseEntity<Map> response = restTemplate.getForEntity("/api/day?timezone=" + timezone, Map.class);
            
            // Then
            assertEquals(200, response.getStatusCode().value(), "Failed for timezone: " + timezone);
            assertNotNull(response.getBody(), "Response body is null for timezone: " + timezone);
            
            Map<String, Object> body = response.getBody();
            assertEquals(timezone, body.get("timezone"), "Timezone mismatch for: " + timezone);
            assertNotNull(body.get("day"), "Day is null for timezone: " + timezone);
            assertTrue(body.get("day").toString().matches("(Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday)"), 
                       "Invalid day format for timezone: " + timezone);
            assertNotNull(body.get("date_time"), "DateTime is null for timezone: " + timezone);
        }
    }

    @Test
    void testGetDayOfWeek_InvalidTimezone() {
        // Given
        String invalidTimezone = "Invalid/Timezone";
        
        // When
        ResponseEntity<Map> response = restTemplate.getForEntity("/api/day?timezone=" + invalidTimezone, Map.class);
        
        // Then
        assertEquals(400, response.getStatusCode().value());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals("Invalid timezone", body.get("error"));
        assertTrue(body.get("message").toString().contains(invalidTimezone));
        assertNotNull(body.get("timestamp"));
    }

    @Test
    void testGetDayOfWeek_BlankTimezone() {
        // When
        ResponseEntity<Map> response = restTemplate.getForEntity("/api/day?timezone=", Map.class);
        
        // Then
        assertEquals(400, response.getStatusCode().value());
    }

    @Test
    void testGetDayOfWeek_MissingTimezone() {
        // When
        ResponseEntity<Map> response = restTemplate.getForEntity("/api/day", Map.class);
        
        // Then
        assertEquals(400, response.getStatusCode().value());
    }

    @Test
    void testEndpointPath() {
        // Given
        String timezone = "Europe/Paris";
        
        // When
        ResponseEntity<Map> response = restTemplate.getForEntity("/api/day?timezone=" + timezone, Map.class);
        
        // Then
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals(timezone, response.getBody().get("timezone"));
    }
}
