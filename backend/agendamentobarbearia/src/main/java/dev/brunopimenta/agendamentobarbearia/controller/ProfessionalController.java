package dev.brunopimenta.agendamentobarbearia.controller;

import dev.brunopimenta.agendamentobarbearia.dto.*;
import dev.brunopimenta.agendamentobarbearia.service.ProfessionalService;
import dev.brunopimenta.agendamentobarbearia.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/professionals")
public class ProfessionalController {
    @Autowired
    ScheduleService scheduleService;

    @Autowired
    ProfessionalService professionalService;

    @GetMapping("/{professionalId}/availability")
    public List<AvailableTimeDto> getAvailability(
            @PathVariable Long professionalId,
            @RequestParam LocalDate date
    ) {
        return scheduleService.getAvailableTimes(professionalId, date);
    }

    @GetMapping("/{professionalId}/schedules")
    public List<ScheduledResponseDto> getSchedules(
            @PathVariable Long professionalId,
            @RequestParam LocalDate date
    ) {
        return scheduleService.getSchedulesByProfessional(
                professionalId,
                date
        );
    }

    @GetMapping("/{professionalId}/next-available-days")
    public List<NextAvailableDayDto> getNextAvailableDays(
            @PathVariable Long professionalId
    ) {
        return scheduleService.findNext7AvailableDays(professionalId);
    }

    @GetMapping
    public List<ProfessionalResponseDto> getAllProfessionals(){
        return professionalService.getAllProfessionals();
    }

}
