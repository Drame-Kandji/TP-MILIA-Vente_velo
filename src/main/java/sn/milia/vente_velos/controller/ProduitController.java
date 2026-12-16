package sn.milia.vente_velos.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.milia.vente_velos.dto.ProduitDto;
import sn.milia.vente_velos.repository.ProduitRepository;

import java.util.List;

@Tag(name = "Produits")
@RestController
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitRepository produitRepository;

    @Operation(summary = "Liste des produits avec leur marque et leur catégorie")
    @GetMapping("/produits")
    public List<ProduitDto> listeProduits() {
        return produitRepository.findAllAvecMarqueEtCategorie()
                .stream()
                .map(ProduitDto::from)
                .toList();
    }
}
