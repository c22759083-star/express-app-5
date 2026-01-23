package com.example.timezone.service;

import com.example.timezone.dto.DayResponse;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.WeekFields;
import java.util.Locale;

@Service
public class TimezoneDayService {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");

    public DayResponse getDayOfWeek(String timezone) {
        // Validate timezone
        try {
            ZoneId zoneId = ZoneId.of(timezone);
            return getDayResponse(zoneId, timezone);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid timezone: " + timezone + ". Please use a valid IANA timezone ID (e.g., 'America/New_York', 'Europe/London').");
        }
    }
    
    private DayResponse getDayResponse(ZoneId zoneId, String timezone) {
        // Get current date and time in the specified timezone
        ZonedDateTime now = ZonedDateTime.now(zoneId);
        
        // Get day of week
        String dayOfWeek = now.getDayOfWeek().getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH);
        
        // Format the date and time
        String formattedDateTime = now.format(DATE_TIME_FORMATTER);
        
        return new DayResponse(timezone, dayOfWeek, formattedDateTime);
    }
}
