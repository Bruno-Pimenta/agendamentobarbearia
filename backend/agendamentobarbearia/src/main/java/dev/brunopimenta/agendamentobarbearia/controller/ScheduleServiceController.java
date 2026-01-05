package dev.brunopimenta.agendamentobarbearia.controller;

import dev.brunopimenta.agendamentobarbearia.dto.ScheduleRequestDto;
import dev.brunopimenta.agendamentobarbearia.service.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedules")
public class ScheduleServiceController {

    @Autowired
    ScheduleService scheduleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void schedule(@RequestBody @Valid ScheduleRequestDto dto) {
        scheduleService.schedule(dto);
    }
}
