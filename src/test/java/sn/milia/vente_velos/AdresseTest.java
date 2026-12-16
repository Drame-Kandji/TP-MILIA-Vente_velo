package sn.milia.vente_velos;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import sn.milia.vente_velos.entity.Adresse;
import sn.milia.vente_velos.entity.Client;
import sn.milia.vente_velos.entity.Magasin;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Question 9 : lecture seule, vérifie que l'Adresse embarquée est bien remplie
@SpringBootTest
@Transactional
class AdresseTest {

    @Autowired
    EntityManager em;

    @Test
    void adresseDuMagasin1() {
        Adresse a = em.find(Magasin.class, 1).getAdresse();
        System.out.println("MAGASIN 1 -> " + a.getRue() + " | " + a.getVille() + " | " + a.getEtat() + " | " + a.getCodeZip());
        assertEquals("Santa Cruz", a.getVille());
    }

    @Test
    void adresseDuClient1() {
        Adresse a = em.find(Client.class, 1).getAdresse();
        System.out.println("CLIENT 1 -> " + a.getRue() + " | " + a.getVille() + " | " + a.getEtat() + " | " + a.getCodeZip());
        assertEquals("Orchard Park", a.getVille());
    }
}
