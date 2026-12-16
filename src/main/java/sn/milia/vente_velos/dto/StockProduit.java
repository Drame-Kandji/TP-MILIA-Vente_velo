package sn.milia.vente_velos.dto;

// Une ligne du stock restant : quantite = somme des quantités de tous les magasins
public record StockProduit(Integer id, String nom, Long quantite) {
}
