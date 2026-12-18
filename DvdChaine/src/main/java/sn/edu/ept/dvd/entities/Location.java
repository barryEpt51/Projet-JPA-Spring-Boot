package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/** Une location (ancien boutique.rental). */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "location")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false)
    private Exemplaire exemplaire;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    /** NOUVEAU : boutique où la location a été faite (le client peut louer partout). */
    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Column(name = "date_location", nullable = false)
    private LocalDateTime dateLocation;

    /** NOUVEAU : date de retour prévue (calculée avec le Tarif de la boutique). */
    @Column(name = "date_retour_prevue", nullable = false)
    private LocalDateTime dateRetourPrevue;

    /** Null tant que le DVD n'est pas rendu. */
    @Column(name = "date_retour")
    private LocalDateTime dateRetour;
}
