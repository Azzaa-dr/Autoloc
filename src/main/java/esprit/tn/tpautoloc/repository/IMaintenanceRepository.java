package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
}
