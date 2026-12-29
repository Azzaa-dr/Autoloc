package esprit.tn.tpautoloc.service.impl;

import java.time.LocalDate;
import esprit.tn.tpautoloc.web.dto.ChiffreAffaireAgenceDTO;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import esprit.tn.tpautoloc.domain.Contrat;
import esprit.tn.tpautoloc.exception.ResourceNotFoundException;
import esprit.tn.tpautoloc.repository.IContratRepository;
import esprit.tn.tpautoloc.service.IContratService;
import esprit.tn.tpautoloc.web.dto.ContratDTO;
import esprit.tn.tpautoloc.web.mapper.ContratMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final ContratMapper contratMapper;

    @Override
    public ContratDTO create(ContratDTO contratDTO) {
        if (contratDTO.getIdContrat() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau contrat ne doit pas avoir d'identifiant");
        }
        Contrat contrat = contratMapper.toEntity(contratDTO);
        Contrat savedContrat = contratRepository.save(contrat);
        return contratMapper.toDTO(savedContrat);
    }

    @Override
    public ContratDTO findById(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        return contratMapper.toDTO(contrat);
    }

    @Override
    public List<ContratDTO> findAll() {
        List<Contrat> contrats = contratRepository.findAll();
        return contratMapper.toDTOList(contrats);
    }

    @Override
    public ContratDTO update(Long id, ContratDTO contratDTO) {
        Contrat existant = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        if (contratDTO.getMontantTotal() != null) {
            existant.setMontantTotal(contratDTO.getMontantTotal());
        }
        if (contratDTO.getDescription() != null) {
            existant.setDescription(contratDTO.getDescription());
        }
        if (contratDTO.getDateDebut() != null) {
            existant.setDateDebut(contratDTO.getDateDebut());
        }
        if (contratDTO.getDateFin() != null) {
            existant.setDateFin(contratDTO.getDateFin());
        }
        Contrat updatedContrat = contratRepository.save(existant);
        return contratMapper.toDTO(updatedContrat);
    }

    @Override
    public void deleteById(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }
        contratRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChiffreAffaireAgenceDTO> chiffreAffaireParAgence() {
        return contratRepository.chiffreAffaireParAgence();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratDTO> trouverContratsAEcheanceProche(LocalDate aujourdhui, LocalDate dateLimite) {
        return contratMapper.toDTOList(
                contratRepository.trouverContratsAEcheanceProche(aujourdhui, dateLimite));
    }
}
