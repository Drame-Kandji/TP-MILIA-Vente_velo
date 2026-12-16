package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "stock", catalog = "production")
public class Stock {

    @EmbeddedId
    private StockId id;

    // Relation entre les deux bases : production.stock -> vente.magasin
    @MapsId("magasinId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID")
    private Magasin magasin;

    @MapsId("produitId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUIT_ID")
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;
}
