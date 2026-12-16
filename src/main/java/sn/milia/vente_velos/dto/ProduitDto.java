package sn.milia.vente_velos.dto;

import sn.milia.vente_velos.entity.Produit;

import java.math.BigDecimal;

// Ce qui est renvoyé en JSON pour un produit (jamais l'entité elle-même)
public record ProduitDto(Integer id, String nom, String marque, String categorie,
                         Short anneeModel, BigDecimal prixDepart) {

    public static ProduitDto from(Produit p) {
        return new ProduitDto(p.getId(), p.getNom(), p.getMarque().getNom(), p.getCategorie().getNom(),
                p.getAnneeModel(), p.getPrixDepart());
    }
}
