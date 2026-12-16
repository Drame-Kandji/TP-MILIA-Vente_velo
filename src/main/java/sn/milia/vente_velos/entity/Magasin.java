package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "magasin", catalog = "vente")
public class Magasin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @Column(name = "TELEPHONE", length = 25)
    private String telephone;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "VILLE")
    private String ville;

    @Column(name = "ETAT", length = 25)
    private String etat;

    @Column(name = "CODE_ZIP", length = 5)
    private String codeZip;
}
