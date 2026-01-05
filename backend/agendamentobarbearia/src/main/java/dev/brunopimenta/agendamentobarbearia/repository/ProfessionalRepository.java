package dev.brunopimenta.agendamentobarbearia.repository;

import dev.brunopimenta.agendamentobarbearia.model.Professional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessionalRepository extends JpaRepository<Professional, Long> {
}
