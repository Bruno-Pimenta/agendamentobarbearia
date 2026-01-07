package dev.brunopimenta.agendamentobarbearia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "scheduled_services",
        indexes = {
                @Index(name = "idx_scheduled_services_date", columnList = "scheduled_at")
        }
)
public class ScheduledService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "professional_id", nullable = false)
    private Professional professional;

    @ManyToOne(optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private BarbershopActivities service;

    @Column(name = "client_name", length = 80, nullable = false)
    private String clientName;

    @Column(name = "scheduled_at", nullable = false)
    private LocalDateTime scheduledAt;

    @Column(name = "whatsapp", length = 20)
    private String whatsapp;

    @Column(name = "email", length = 120)
    private String email;
}
