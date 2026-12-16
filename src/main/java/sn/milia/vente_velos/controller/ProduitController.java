package sn.milia.vente_velos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import sn.milia.vente_velos.repository.ProduitRepository;

@Controller
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitRepository produitRepository;

    @GetMapping("/produits")
    public String listeProduits(Model model) {
        model.addAttribute("produits", produitRepository.findAllAvecMarqueEtCategorie());
        return "produits";
    }
}
