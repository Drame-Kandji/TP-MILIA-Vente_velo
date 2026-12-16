package sn.milia.vente_velos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.milia.vente_velos.dto.EmployeDto;
import sn.milia.vente_velos.repository.EmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeService {

    private final EmployeRepository employeRepository;

    public List<EmployeDto> listerEmployes() {
        return employeRepository.findAllAvecMagasinEtManager()
                .stream()
                .map(EmployeDto::from)
                .toList();
    }
}
