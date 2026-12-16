package sn.milia.vente_velos.dto;

import sn.milia.vente_velos.entity.Employe;

// Ce qui est renvoyé en JSON pour un employé (jamais l'entité elle-même)
public record EmployeDto(Integer id, String prenom, String nom, String email, String telephone,
                         Boolean actif, String magasin, String manager) {

    public static EmployeDto from(Employe e) {
        String manager = (e.getManager() == null)
                ? null
                : e.getManager().getPrenom() + " " + e.getManager().getNom();
        return new EmployeDto(e.getId(), e.getPrenom(), e.getNom(), e.getEmail(), e.getTelephone(),
                e.getActif(), e.getMagasin().getNom(), manager);
    }
}
