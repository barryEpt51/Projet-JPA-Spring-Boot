package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Un paiement (ancien boutique.payment). */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "paiement")
public class Paiement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // BIGINT au lieu de SMALLINT (65 535 paiements max)

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    /** DECIMAL(10,2) au lieu de DECIMAL(5,2) (999,99 max). */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montant;

    /** Code ISO de la devise du paiement. */
    @Column(nullable = false, length = 3)
    private String devise;

    @Column(name = "date_paiement", nullable = false)
    private LocalDateTime datePaiement;
}
