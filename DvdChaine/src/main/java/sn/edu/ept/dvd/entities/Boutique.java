package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/** Boutique de la chaîne (ancien boutique.store). */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "boutique")
public class Boutique {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // BIGINT : plus de limite à 255 boutiques

    @Column(nullable = false, unique = true, length = 100)
    private String nom;

    @Embedded
    private Adresse adresse;

    /** Code ISO 4217 de la devise (XOF, EUR, USD...) : les boutiques peuvent être dans plusieurs pays. */
    @Column(nullable = false, length = 3)
    private String devise = "XOF";

    /** Manager : @ManyToOne (et non plus @OneToOne unique) -> un manager peut gérer plusieurs boutiques. */
    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Employe manager;

    @CreationTimestamp
    @Column(name = "date_creation", updatable = false)
    private LocalDateTime dateCreation;

    @UpdateTimestamp
    @Column(name = "date_modification")
    private LocalDateTime dateModification;
}
