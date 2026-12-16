package sn.milia.vente_velos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.milia.vente_velos.dto.EmployeDto;
import sn.milia.vente_velos.repository.EmployeRepository;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeRepository employeRepository;

    @GetMapping("/employes")
    public List<EmployeDto> listeEmployes() {
        return employeRepository.findAllAvecMagasinEtManager()
                .stream()
                .map(EmployeDto::from)
                .toList();
    }
}
