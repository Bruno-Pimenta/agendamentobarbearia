package dev.brunopimenta.agendamentobarbearia.repository;

import dev.brunopimenta.agendamentobarbearia.model.ScheduledService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScheduledServiceRepository extends JpaRepository<ScheduledService, Long> {
    List<ScheduledService> findByProfessionalIdAndScheduledAtBetween(
            Long professionalId,
            LocalDateTime startOfDay,
            LocalDateTime endOfDay
    );

    List<ScheduledService> findByProfessionalIdAndScheduledAtBetweenOrderByScheduledAtAsc(
            Long professionalId,
            LocalDateTime start,
            LocalDateTime end
    );
}
