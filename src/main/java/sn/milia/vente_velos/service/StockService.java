package sn.milia.vente_velos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.milia.vente_velos.dto.StockProduit;
import sn.milia.vente_velos.repository.StockRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StockService {

    private final StockRepository stockRepository;

    public List<StockProduit> stockRestantParProduit() {

        return stockRepository.findStockRestantParProduit();
    }
}
