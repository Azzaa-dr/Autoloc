package esprit.tn.tpautoloc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

/**
 * GlobalExceptionHandler - Gère les exceptions de validation
 * PARTIE 5: Afficher les messages d'erreur de validation
 * 
 * Cette classe intercepte les exceptions MethodArgumentNotValidException
 * et retourne un ResponseEntity avec les erreurs de validation formatées.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Gère les erreurs de validation Bean Validation
     * Appelée quand @Valid valide un objet et trouve des erreurs
     * 
     * @param ex l'exception MethodArgumentNotValidException
     * @param request la requête web
     * @return ResponseEntity avec status 400 et map des erreurs
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            MethodArgumentNotValidException ex,
            WebRequest request) {
        
        // Créer une map pour stocker les erreurs de validation
        Map<String, String> erreurs = new HashMap<>();
        
        // Parcourir tous les champs en erreur
        ex.getBindingResult().getFieldErrors().forEach(err ->
            erreurs.put(err.getField(), err.getDefaultMessage())
        );
        
        // Retourner 400 Bad Request avec les erreurs
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(erreurs);
    }

    /**
     * Gère les erreurs ResourceNotFoundException
     * Appelée quand une ressource n'est pas trouvée
     * 
     * @param ex l'exception ResourceNotFoundException
     * @param request la requête web
     * @return ResponseEntity avec status 404 et message d'erreur
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            WebRequest request) {
        
        Map<String, String> erreur = new HashMap<>();
        erreur.put("erreur", ex.getMessage());
        
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(erreur);
    }

    /**
     * Gère les erreurs d'arguments illégaux
     * Appelée quand un argument n'est pas valide
     * 
     * @param ex l'exception IllegalArgumentException
     * @param request la requête web
     * @return ResponseEntity avec status 400 et message d'erreur
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(
            IllegalArgumentException ex,
            WebRequest request) {
        
        Map<String, String> erreur = new HashMap<>();
        erreur.put("erreur", ex.getMessage());
        
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(erreur);
    }

    /**
     * Gère les autres exceptions
     * Appelée pour toute exception non gérée
     * 
     * @param ex l'exception Exception
     * @param request la requête web
     * @return ResponseEntity avec status 500 et message d'erreur générique
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGlobalException(
            Exception ex,
            WebRequest request) {
        
        Map<String, String> erreur = new HashMap<>();
        erreur.put("erreur", "Une erreur est survenue: " + ex.getMessage());
        
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(erreur);
    }
}
