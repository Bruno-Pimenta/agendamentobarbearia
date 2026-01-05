package dev.brunopimenta.agendamentobarbearia.repository;

import dev.brunopimenta.agendamentobarbearia.model.BarbershopService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarbershopServiceRepository extends JpaRepository<BarbershopService, Long> {
}
