package dev.brunopimenta.agendamentobarbearia.controller;

import dev.brunopimenta.agendamentobarbearia.dto.BarbershopActivitiesDto;
import dev.brunopimenta.agendamentobarbearia.service.BarbershopActivitiesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/services")
public class BarbershopActivitiesController {

    @Autowired
    BarbershopActivitiesService barbershopActivitiesService;

    @GetMapping
    public List<BarbershopActivitiesDto> getAllBarbershopActivities(){
        return barbershopActivitiesService.getAllBarbershopActivities();
    }

}
