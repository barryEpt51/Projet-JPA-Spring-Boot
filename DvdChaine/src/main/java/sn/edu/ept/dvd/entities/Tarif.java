package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * NOUVEAU : prix d'un film dans une boutique donnée.
 * Chaque boutique fixe ses propres tarifs (un seul tarif par couple boutique/film).
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "tarif",
        uniqueConstraints = @UniqueConstraint(name = "uk_tarif_boutique_film",
                columnNames = {"boutique_id", "film_id"}))
public class Tarif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @ManyToOne(optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @Column(name = "prix_location", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixLocation;

    @Column(name = "duree_location_jours", nullable = false)
    private Integer dureeLocationJours = 3;

    @Column(name = "cout_remplacement", nullable = false, precision = 10, scale = 2)
    private BigDecimal coutRemplacement;
}
