package sn.edu.ept.dvd.entities.enums;

import lombok.Getter;

/**
 * Classification d'un film (remplace la colonne ENUM MySQL "rating").
 * Ajouter une valeur ne demande plus de ALTER TABLE.
 */
@Getter
public enum Classification {
    G("G"),
    PG("PG"),
    PG_13("PG-13"),
    R("R"),
    NC_17("NC-17");

    private final String libelle;

    Classification(String libelle) {
        this.libelle = libelle;
    }
}
