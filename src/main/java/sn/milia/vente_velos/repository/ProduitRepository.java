package sn.milia.vente_velos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.milia.vente_velos.entity.Produit;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    // join fetch : marque et catégorie chargées dans la même requête (évite le N+1)
    @Query("select p from Produit p join fetch p.marque join fetch p.categorie order by p.id")
    List<Produit> findAllAvecMarqueEtCategorie();
}
