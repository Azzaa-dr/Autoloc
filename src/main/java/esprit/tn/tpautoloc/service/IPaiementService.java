package esprit.tn.tpautoloc.service;

import java.util.List;
import esprit.tn.tpautoloc.domain.Paiement;
import esprit.tn.tpautoloc.web.dto.PaiementDTO;

public interface IPaiementService {
    List<Paiement> findAll();

    Paiement findById(Long id);

    PaiementDTO create(PaiementDTO paiementDTO);

    PaiementDTO update(Long id, PaiementDTO paiementDTO);

    void deleteById(Long id);
}
