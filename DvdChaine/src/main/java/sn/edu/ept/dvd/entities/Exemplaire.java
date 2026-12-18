package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import sn.edu.ept.dvd.entities.enums.StatutExemplaire;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** Un DVD physique (ancien stock.inventory), avec son état et sa boutique actuelle. */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "exemplaire")
public class Exemplaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code_barre", nullable = false, unique = true, length = 50)
    private String codeBarre;

    @ManyToOne(optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    /** Boutique où se trouve actuellement l'exemplaire (change lors d'un transfert). */
    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutExemplaire statut = StatutExemplaire.DISPONIBLE;

    @Column(name = "date_acquisition")
    private LocalDate dateAcquisition;

    @CreationTimestamp
    @Column(name = "date_creation", updatable = false)
    private LocalDateTime dateCreation;

    @UpdateTimestamp
    @Column(name = "date_modification")
    private LocalDateTime dateModification;
}
