package sn.milia.vente_velos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.milia.vente_velos.dto.StockProduit;
import sn.milia.vente_velos.repository.StockRepository;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StockController {

    private final StockRepository stockRepository;

    @GetMapping("/stocks")
    public List<StockProduit> stockRestant() {
        return stockRepository.findStockRestantParProduit();
    }
}
