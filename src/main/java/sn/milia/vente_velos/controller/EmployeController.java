package sn.milia.vente_velos.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.milia.vente_velos.dto.EmployeDto;
import sn.milia.vente_velos.repository.EmployeRepository;

import java.util.List;

@Tag(name = "Employés")
@RestController
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeRepository employeRepository;

    @Operation(summary = "Liste des employés avec leur magasin et leur manager")
    @GetMapping("/employes")
    public List<EmployeDto> listeEmployes() {
        return employeRepository.findAllAvecMagasinEtManager()
                .stream()
                .map(EmployeDto::from)
                .toList();
    }
}
