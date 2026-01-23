package com.example.timezone.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DayResponse {
    
    private String timezone;
    private String day;
    
    @JsonProperty("date_time")
    private String dateTime;
    
    public DayResponse() {}
    
    public DayResponse(String timezone, String day, String dateTime) {
        this.timezone = timezone;
        this.day = day;
        this.dateTime = dateTime;
    }
    
    public String getTimezone() {
        return timezone;
    }
    
    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }
    
    public String getDay() {
        return day;
    }
    
    public void setDay(String day) {
        this.day = day;
    }
    
    public String getDateTime() {
        return dateTime;
    }
    
    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
}
