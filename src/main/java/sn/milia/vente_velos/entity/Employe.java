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

// prenom, nom, email et telephone sont hérités de Personne
@Getter
@Setter
@Entity
@Table(name = "employe", catalog = "vente")
public class Employe extends Personne {

    // Pas de @GeneratedValue : employe.ID n'est pas en AUTO_INCREMENT
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "ACTIF", nullable = false)
    private Boolean actif;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    // Auto-relation : le manager est lui-même un employé (peut être null)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MANAGER_ID")
    private Employe manager;
}
