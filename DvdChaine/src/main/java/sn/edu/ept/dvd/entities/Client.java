package sn.edu.ept.dvd.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Client de la chaîne (ancien client.customer).
 * Il n'est plus rattaché à une seule boutique : il peut louer dans toutes.
 * Il possède un compte (email + mot de passe hérités de Personne) pour l'application Angular.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "client")
public class Client extends Personne {

    /** Numéro de carte de fidélité, valable dans toutes les boutiques. */
    @Column(name = "numero_carte", unique = true, length = 20)
    private String numeroCarte;
}
