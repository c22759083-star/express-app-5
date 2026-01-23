package com.example.timezone.controller;

import com.example.timezone.dto.DayResponse;
import com.example.timezone.service.TimezoneDayService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Validated
public class TimezoneDayController {

    private final TimezoneDayService timezoneDayService;

    @Autowired
    public TimezoneDayController(TimezoneDayService timezoneDayService) {
        this.timezoneDayService = timezoneDayService;
    }

    @GetMapping("/day")
    public ResponseEntity<DayResponse> getDayOfWeek(
            @RequestParam @NotBlank(message = "Timezone cannot be blank") String timezone) {
        
        DayResponse dayResponse = timezoneDayService.getDayOfWeek(timezone);
        return ResponseEntity.ok(dayResponse);
    }
}


