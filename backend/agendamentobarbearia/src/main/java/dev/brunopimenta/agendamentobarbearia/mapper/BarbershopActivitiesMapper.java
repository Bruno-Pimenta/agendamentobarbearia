package dev.brunopimenta.agendamentobarbearia.mapper;

import dev.brunopimenta.agendamentobarbearia.dto.BarbershopActivitiesDto;
import dev.brunopimenta.agendamentobarbearia.model.BarbershopActivities;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
public class BarbershopActivitiesMapper {
    public BarbershopActivitiesDto entityToDto(BarbershopActivities barbershopActivities){
        return new BarbershopActivitiesDto(
                barbershopActivities.getId(),
                barbershopActivities.getName(),
                barbershopActivities.getDescription(),
                barbershopActivities.getPrice(),
                barbershopActivities.getServiceImageUrl()
        );
    }
}
