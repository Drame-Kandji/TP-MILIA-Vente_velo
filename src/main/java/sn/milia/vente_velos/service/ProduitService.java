package sn.milia.vente_velos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.milia.vente_velos.dto.ProduitDto;
import sn.milia.vente_velos.repository.ProduitRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<ProduitDto> listerProduits() {
        return produitRepository.findAllAvecMarqueEtCategorie()
                .stream()
                .map(ProduitDto::from)
                .toList();
    }
}
