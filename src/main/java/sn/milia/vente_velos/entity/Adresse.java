package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

// Objet "valeur" sans table ni id : ses colonnes sont dans la table
// de l'entité qui l'utilise (magasin ou client).
@Getter
@Setter
@Embeddable
public class Adresse {

    @Column(name = "ADRESSE")
    private String rue;

    @Column(name = "VILLE")
    private String ville;

    @Column(name = "ETAT")
    private String etat;

    @Column(name = "CODE_ZIP")
    private String codeZip;
}
