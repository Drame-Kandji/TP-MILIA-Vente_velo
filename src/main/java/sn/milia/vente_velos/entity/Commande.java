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

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "commande", catalog = "vente")
public class Commande {

    @Id
    @Column(name = "NUMERO")
    private Integer numero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @Column(name = "STATUT", nullable = false)
    private Byte statut;

    @Column(name = "DATE_COMMANDE", nullable = false)
    private LocalDate dateCommande;

    @Column(name = "DATE_LIVRAISON_VOULUE", nullable = false)
    private LocalDate dateLivraisonVoulue;

    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "VENDEUR_ID", nullable = false)
    private Employe vendeur;
}
