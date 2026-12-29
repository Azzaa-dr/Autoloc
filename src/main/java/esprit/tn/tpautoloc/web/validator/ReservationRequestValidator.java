package esprit.tn.tpautoloc.web.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import esprit.tn.tpautoloc.web.dto.ReservationRequestDTO;
import java.time.LocalDate;

@Component
public class ReservationRequestValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return ReservationRequestDTO.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        ReservationRequestDTO dto = (ReservationRequestDTO) target;

        if (dto.getDateDebut() == null || dto.getDateFin() == null) {
            return;
        }

        if (dto.getDateDebut().isBefore(LocalDate.now())) {
            errors.rejectValue("dateDebut",
                    "reservation.dateDebut.passee",
                    "La date de début doit être aujourd'hui ou dans le futur");
        }

        if (dto.getDateFin().isBefore(dto.getDateDebut()) || dto.getDateFin().isEqual(dto.getDateDebut())) {
            errors.rejectValue("dateFin",
                    "reservation.dates.invalides",
                    "La date de fin doit être postérieure à la date de début");
        }
    }
}
