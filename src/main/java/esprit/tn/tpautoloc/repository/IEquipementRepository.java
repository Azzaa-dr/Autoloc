package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.domain.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEquipementRepository extends JpaRepository<Equipement, Long> {
}
