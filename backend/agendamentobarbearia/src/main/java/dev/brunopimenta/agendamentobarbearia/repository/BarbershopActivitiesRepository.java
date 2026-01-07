package dev.brunopimenta.agendamentobarbearia.repository;

import dev.brunopimenta.agendamentobarbearia.model.BarbershopActivities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarbershopActivitiesRepository extends JpaRepository<BarbershopActivities, Long> {
}
