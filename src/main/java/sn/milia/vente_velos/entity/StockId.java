package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class StockId implements Serializable {

    @Column(name = "MAGASIN_ID")
    private Integer magasinId;

    @Column(name = "PRODUIT_ID")
    private Integer produitId;
}
