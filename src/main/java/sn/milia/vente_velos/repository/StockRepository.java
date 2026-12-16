package sn.milia.vente_velos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.milia.vente_velos.dto.StockProduit;
import sn.milia.vente_velos.entity.Stock;
import sn.milia.vente_velos.entity.StockId;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, StockId> {

    // Somme des quantités de tous les magasins, pour chaque produit.
    // LEFT JOIN : garde les produits sans ligne de stock ; coalesce remplace alors null par 0.
    @Query("""
            select new sn.milia.vente_velos.dto.StockProduit(p.id, p.nom, coalesce(sum(s.quantite), 0L))
            from Produit p
            left join Stock s on s.produit = p
            group by p.id, p.nom
            order by p.id
            """)
    List<StockProduit> findStockRestantParProduit();
}
