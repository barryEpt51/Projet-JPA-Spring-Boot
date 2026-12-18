package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Classe mère commune à Employe et Client (héritage @MappedSuperclass) :
 * pas de table "personne", ses attributs sont recopiés dans chaque table fille.
 */
@Getter
@Setter
@NoArgsConstructor
@MappedSuperclass
public abstract class Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String prenom;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    /** Hash BCrypt (60 caractères) au lieu de l'ancien VARCHAR(40) type SHA-1. */
    @Column(name = "mot_de_passe", length = 60)
    private String motDePasse;

    @Embedded
    private Adresse adresse;

    @Column(nullable = false)
    private boolean actif = true;

    @CreationTimestamp
    @Column(name = "date_creation", updatable = false)
    private LocalDateTime dateCreation;

    @UpdateTimestamp
    @Column(name = "date_modification")
    private LocalDateTime dateModification;
}
