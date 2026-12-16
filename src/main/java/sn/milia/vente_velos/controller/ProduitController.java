package sn.milia.vente_velos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.milia.vente_velos.dto.ProduitDto;
import sn.milia.vente_velos.repository.ProduitRepository;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitRepository produitRepository;

    @GetMapping("/produits")
    public List<ProduitDto> listeProduits() {
        return produitRepository.findAllAvecMarqueEtCategorie()
                .stream()
                .map(ProduitDto::from)
                .toList();
    }
}
