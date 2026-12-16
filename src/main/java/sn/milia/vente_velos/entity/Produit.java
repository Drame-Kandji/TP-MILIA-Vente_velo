package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "produit", catalog = "production")
public class Produit {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MARQUE_ID", nullable = false)
    private Marque marque;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CATEGORIE_ID", nullable = false)
    private Categorie categorie;

    @Column(name = "ANNEE_MODEL", nullable = false)
    private Short anneeModel;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;
}
