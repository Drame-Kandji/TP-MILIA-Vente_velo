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

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "article_commande", catalog = "vente")
public class ArticleCommande {

    @EmbeddedId
    private ArticleCommandeId id;

    // NUMERO_COMMANDE fait partie de la clé ET référence commande
    @MapsId("numeroCommande")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "NUMERO_COMMANDE")
    private Commande commande;

    // Relation entre les deux bases : vente.article_commande -> production.produit
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    @Column(name = "REMISE", nullable = false, precision = 10, scale = 2)
    private BigDecimal remise;
}
