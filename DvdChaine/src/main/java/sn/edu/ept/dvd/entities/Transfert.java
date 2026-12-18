package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/** NOUVEAU : déplacement d'un exemplaire d'une boutique vers une autre. */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "transfert")
public class Transfert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false)
    private Exemplaire exemplaire;

    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_depart_id", nullable = false)
    private Boutique boutiqueDepart;

    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_arrivee_id", nullable = false)
    private Boutique boutiqueArrivee;

    /** Employé qui a enregistré le transfert. */
    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;

    @Column(name = "date_envoi", nullable = false)
    private LocalDateTime dateEnvoi;

    /** Null tant que l'exemplaire n'est pas arrivé. */
    @Column(name = "date_reception")
    private LocalDateTime dateReception;
}
