package sn.milia.vente_velos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.milia.vente_velos.entity.Employe;

import java.util.List;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {

    @Query("select e from Employe e join fetch e.magasin left join fetch e.manager order by e.id")
    List<Employe> findAllAvecMagasinEtManager();
}
