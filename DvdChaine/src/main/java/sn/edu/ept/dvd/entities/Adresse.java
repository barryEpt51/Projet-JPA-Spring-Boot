package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Adresse intégrée (@Embeddable) dans Boutique, Employe et Client.
 * Remplace l'ancienne table client.address partagée par tout le monde :
 * chaque adresse appartient désormais à son propriétaire.
 */
@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class Adresse {
    @Column(length = 100)
    private String rue;

    @Column(length = 100)
    private String complement;

    @Column(length = 50)
    private String quartier;

    @Column(name = "code_postal", length = 10)
    private String codePostal;

    @Column(length = 20)
    private String telephone;

    @ManyToOne
    @JoinColumn(name = "ville_id")
    private Ville ville;
}
