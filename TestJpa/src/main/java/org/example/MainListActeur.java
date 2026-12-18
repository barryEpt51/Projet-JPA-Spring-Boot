package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.example.entities.Actor;

import java.util.List;

public class MainListActeur {
    static void main() {
        try (
                EntityManagerFactory emf = Persistence.createEntityManagerFactory("TestJpaPU");
                EntityManager em = emf.createEntityManager()) {

            // JPQL : on interroge l'entité Actor (et non la table stock.actor)
            String jpql = "select a from Actor a order by a.lastName, a.firstName";
            TypedQuery<Actor> query = em.createQuery(jpql, Actor.class);
            List<Actor> acteurs = query.getResultList();

            System.out.println("  ******* Liste des acteurs ******");
            for (Actor a : acteurs) {
                System.out.println(a.getId() + " - " + a.getFirstName() + " " + a.getLastName());
            }
            System.out.println("Nombre total d'acteurs : " + acteurs.size());
        }
    }
}
