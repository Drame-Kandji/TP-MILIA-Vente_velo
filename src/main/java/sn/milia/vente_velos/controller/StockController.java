package sn.milia.vente_velos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import sn.milia.vente_velos.repository.StockRepository;

@Controller
@RequiredArgsConstructor
public class StockController {

    private final StockRepository stockRepository;

    @GetMapping("/stocks")
    public String stockRestant(Model model) {
        model.addAttribute("stocks", stockRepository.findStockRestantParProduit());
        return "stocks";
    }
}
