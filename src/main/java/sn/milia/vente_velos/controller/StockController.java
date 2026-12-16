package sn.milia.vente_velos.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.milia.vente_velos.dto.StockProduit;
import sn.milia.vente_velos.service.StockService;

import java.util.List;

@Tag(name = "Stock")
@RestController
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @Operation(summary = "Stock restant par produit (somme des quantités de tous les magasins, 0 si aucun stock)")
    @GetMapping("/stocks")
    public List<StockProduit> stockRestant() {
        return stockService.stockRestantParProduit();
    }
}
