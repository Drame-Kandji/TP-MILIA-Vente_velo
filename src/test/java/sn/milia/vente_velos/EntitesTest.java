package sn.milia.vente_velos;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import sn.milia.vente_velos.entity.ArticleCommande;
import sn.milia.vente_velos.entity.Employe;
import sn.milia.vente_velos.entity.Stock;

// Question 3 : vérifie, en lecture seule, que les 9 entités sont bien mappées sur la base réelle.
@SpringBootTest
@Transactional
class EntitesTest {

    @Autowired
    EntityManager em;

    @Test
    void compterEtNaviguer() {
        for (String e : new String[]{"Categorie", "Marque", "Produit", "Stock",
                "Magasin", "Employe", "Client", "Commande", "ArticleCommande"}) {
            Long n = em.createQuery("select count(x) from " + e + " x", Long.class).getSingleResult();
            System.out.println("COUNT " + e + " = " + n);
        }

        Stock s = em.createQuery("select s from Stock s order by s.id.magasinId, s.id.produitId", Stock.class)
                .setMaxResults(1).getSingleResult();
        System.out.println("STOCK -> magasin=" + s.getMagasin().getNom()
                + " | produit=" + s.getProduit().getNom()
                + " | marque=" + s.getProduit().getMarque().getNom()
                + " | quantite=" + s.getQuantite());

        ArticleCommande a = em.createQuery("select a from ArticleCommande a order by a.id.numeroCommande, a.id.ligne",
                ArticleCommande.class).setMaxResults(1).getSingleResult();
        System.out.println("ARTICLE -> commande=" + a.getCommande().getNumero()
                + " | client=" + a.getCommande().getClient().getNom()
                + " | vendeur=" + a.getCommande().getVendeur().getNom()
                + " | produit=" + a.getProduit().getNom());

        Employe e = em.find(Employe.class, 2);
        System.out.println("EMPLOYE 2 -> " + e.getPrenom() + " " + e.getNom()
                + " | manager=" + e.getManager().getPrenom() + " " + e.getManager().getNom()
                + " | magasin=" + e.getMagasin().getNom());
    }
}
