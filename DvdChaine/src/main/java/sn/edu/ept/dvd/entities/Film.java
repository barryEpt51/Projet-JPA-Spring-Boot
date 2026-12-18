package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.edu.ept.dvd.entities.enums.BonusDvd;
import sn.edu.ept.dvd.entities.enums.Classification;

import java.util.HashSet;
import java.util.Set;

/**
 * Film du catalogue, commun à toutes les boutiques.
 * Les prix ne sont plus ici : ils sont dans Tarif (un prix par boutique).
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "film", indexes = @Index(name = "idx_film_titre", columnList = "titre"))
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    /** Integer au lieu du type MySQL YEAR. */
    @Column(name = "annee_sortie")
    private Integer anneeSortie;

    /** Durée en minutes. */
    private Integer duree;

    /** Enum Java stockée en texte au lieu d'un ENUM MySQL. */
    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Classification classification;

    /** Collection d'enums (table film_bonus) au lieu d'un SET MySQL. */
    @ElementCollection
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "film_bonus", joinColumns = @JoinColumn(name = "film_id"))
    @Column(name = "bonus", length = 30)
    private Set<BonusDvd> bonus = new HashSet<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "langue_id", nullable = false)
    private Langue langue;

    @ManyToOne
    @JoinColumn(name = "langue_originale_id")
    private Langue langueOriginale;

    /** Ancienne table film_actor : simple table de jointure gérée par JPA. */
    @ManyToMany
    @JoinTable(name = "film_acteur",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "acteur_id"))
    private Set<Acteur> acteurs = new HashSet<>();

    /** Ancienne table film_category. */
    @ManyToMany
    @JoinTable(name = "film_categorie",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "categorie_id"))
    private Set<Categorie> categories = new HashSet<>();
}
