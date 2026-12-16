package sn.milia.vente_velos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import sn.milia.vente_velos.repository.EmployeRepository;

@Controller
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeRepository employeRepository;

    @GetMapping("/employes")
    public String listeEmployes(Model model) {
        model.addAttribute("employes", employeRepository.findAllAvecMagasinEtManager());
        return "employes";
    }
}
