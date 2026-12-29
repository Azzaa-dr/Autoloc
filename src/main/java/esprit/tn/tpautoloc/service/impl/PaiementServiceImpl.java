package esprit.tn.tpautoloc.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import esprit.tn.tpautoloc.domain.Paiement;
import esprit.tn.tpautoloc.domain.Contrat;
import esprit.tn.tpautoloc.exception.ResourceNotFoundException;
import esprit.tn.tpautoloc.repository.IPaiementRepository;
import esprit.tn.tpautoloc.repository.IContratRepository;
import esprit.tn.tpautoloc.service.IPaiementService;
import esprit.tn.tpautoloc.web.dto.PaiementDTO;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService {

    private final IPaiementRepository paiementRepository;
    private final IContratRepository contratRepository;

    @Override
    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement findById(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement", id));
    }

    @Override
    public PaiementDTO create(PaiementDTO paiementDTO) {
        // Récupérer le contrat
        Contrat contrat = contratRepository.findById(paiementDTO.getContratId())
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", paiementDTO.getContratId()));

        // Créer le paiement
        Paiement paiement = new Paiement();
        paiement.setMontant(paiementDTO.getMontant());
        paiement.setDatePaiement(paiementDTO.getDatePaiement());
        paiement.setModePaiement(paiementDTO.getModePaiement());
        paiement.setContrat(contrat);

        Paiement saved = paiementRepository.save(paiement);

        // Retourner le DTO
        PaiementDTO result = new PaiementDTO();
        result.setIdPaiement(saved.getIdPaiement());
        result.setMontant(saved.getMontant());
        result.setDatePaiement(saved.getDatePaiement());
        result.setModePaiement(saved.getModePaiement());
        result.setContratId(saved.getContrat().getIdContrat());

        return result;
    }

    @Override
    public PaiementDTO update(Long id, PaiementDTO paiementDTO) {
        Paiement paiement = findById(id);

        paiement.setMontant(paiementDTO.getMontant());
        paiement.setDatePaiement(paiementDTO.getDatePaiement());
        paiement.setModePaiement(paiementDTO.getModePaiement());

        Paiement updated = paiementRepository.save(paiement);

        PaiementDTO result = new PaiementDTO();
        result.setIdPaiement(updated.getIdPaiement());
        result.setMontant(updated.getMontant());
        result.setDatePaiement(updated.getDatePaiement());
        result.setModePaiement(updated.getModePaiement());
        result.setContratId(updated.getContrat().getIdContrat());

        return result;
    }

    @Override
    public void deleteById(Long id) {
        if (!paiementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Paiement", id);
        }
        paiementRepository.deleteById(id);
    }
}
