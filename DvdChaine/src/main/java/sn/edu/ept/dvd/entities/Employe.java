package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sn.edu.ept.dvd.entities.enums.Role;

/** Employé de la chaîne (ancien boutique.staff). */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "employe")
public class Employe extends Personne {

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role = Role.EMPLOYE;

    /** Chemin/URL de la photo au lieu d'un BLOB stocké dans la table. */
    @Column(name = "photo_url")
    private String photoUrl;

    /** Boutique d'affectation (peut être null : un ADMIN travaille pour toute la chaîne). */
    @ManyToOne
    @JoinColumn(name = "boutique_id")
    private Boutique boutique;
}
