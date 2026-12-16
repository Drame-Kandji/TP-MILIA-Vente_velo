package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

// Classe mère commune à Employe et Client.
// @MappedSuperclass : pas de table "personne", ses champs sont recopiés
// dans la table de chaque classe fille (employe et client).
@Getter
@Setter
@MappedSuperclass
public abstract class Personne {

    @Column(name = "PRENOM", nullable = false)
    private String prenom;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @Column(name = "EMAIL", nullable = false)
    private String email;

    @Column(name = "TELEPHONE", length = 25)
    private String telephone;
}
