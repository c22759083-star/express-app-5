package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.DayOfWeek;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TimezoneController {

    @GetMapping("/day")
    public Map<String, String> getDayOfWeek(@RequestParam String timezone) {
        try {
            // Get the ZoneId for the given timezone
            ZoneId zoneId = ZoneId.of(timezone);
            
            // Get current date and time in that timezone
            ZonedDateTime now = ZonedDateTime.now(zoneId);
            
            // Get the day of week and format it nicely
            DayOfWeek dayOfWeek = now.getDayOfWeek();
            String day = dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            
            return Map.of(
                "timezone", timezone,
                "day", day
            );
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid timezone: " + timezone, e);
        }
    }
}
