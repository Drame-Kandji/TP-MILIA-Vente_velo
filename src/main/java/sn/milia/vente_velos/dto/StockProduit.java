package sn.milia.vente_velos.dto;

// DTO en lecture seule : une ligne de la page /stocks
public record StockProduit(Integer id, String nom, Long stockRestant) {
}
