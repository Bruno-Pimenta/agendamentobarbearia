package dev.brunopimenta.agendamentobarbearia.service;

import dev.brunopimenta.agendamentobarbearia.dto.BarbershopActivitiesDto;
import dev.brunopimenta.agendamentobarbearia.mapper.BarbershopActivitiesMapper;
import dev.brunopimenta.agendamentobarbearia.repository.BarbershopActivitiesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarbershopActivitiesService {
    @Autowired
    BarbershopActivitiesRepository barbershopActivitiesRepository;

    public List<BarbershopActivitiesDto> getAllBarbershopActivities(){
        BarbershopActivitiesMapper barbershopActivitiesMapper = new BarbershopActivitiesMapper();
        return barbershopActivitiesRepository.findAll()
                .stream()
                .map(barbershopActivitiesMapper::entityToDto)
                .toList();
    }
}
