package dev.brunopimenta.agendamentobarbearia.mapper;

import dev.brunopimenta.agendamentobarbearia.dto.ProfessionalResponseDto;
import dev.brunopimenta.agendamentobarbearia.model.Professional;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@Component
public class ProfessionalMapper {

    public ProfessionalResponseDto entityToDto(Professional profissional){
        return new ProfessionalResponseDto(
                profissional.getId(),
                profissional.getName(),
                profissional.getProfileImageUrl()
        );
    }
}
