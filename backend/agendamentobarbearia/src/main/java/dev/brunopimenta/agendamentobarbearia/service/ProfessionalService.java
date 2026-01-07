package dev.brunopimenta.agendamentobarbearia.service;


import dev.brunopimenta.agendamentobarbearia.dto.ProfessionalResponseDto;
import dev.brunopimenta.agendamentobarbearia.mapper.ProfessionalMapper;
import dev.brunopimenta.agendamentobarbearia.model.Professional;
import dev.brunopimenta.agendamentobarbearia.repository.BarbershopActivitiesRepository;
import dev.brunopimenta.agendamentobarbearia.repository.ProfessionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessionalService {

    @Autowired
    BarbershopActivitiesRepository barbershopActivitiesRepository;

    @Autowired
    ProfessionalRepository professionalRepository;

    private final ProfessionalMapper professionalMapper = new ProfessionalMapper();

    public List<ProfessionalResponseDto> getAllProfessionals(){
        List<Professional> professionals = professionalRepository.findAll();
        return professionals.stream().map(professionalMapper :: entityToDto)
                .toList();
    }
}
