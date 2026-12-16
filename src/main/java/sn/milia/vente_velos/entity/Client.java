package sn.milia.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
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

    // ADRESSE, VILLE, ETAT, CODE_ZIP regroupés dans Adresse
    @Embedded
    private Adresse adresse;
}
