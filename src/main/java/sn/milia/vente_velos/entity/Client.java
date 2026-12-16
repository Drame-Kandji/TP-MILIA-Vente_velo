package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

// prenom, nom, email et telephone sont hérités de Personne
@Getter
@Setter
@Entity
@Table(name = "client", catalog = "vente")
public class Client extends Personne {

    // client.ID est en AUTO_INCREMENT
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "VILLE", length = 50)
    private String ville;

    @Column(name = "ETAT", length = 25)
    private String etat;

    @Column(name = "CODE_ZIP", length = 5)
    private String codeZip;
}
