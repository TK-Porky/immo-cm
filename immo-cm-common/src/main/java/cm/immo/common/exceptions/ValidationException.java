package cm.immo.common.exceptions;

import java.util.Map;

/**
 * Exception levée en cas d'erreurs de validation métier (champs invalides).
 * Transporte une map champ → message d'erreur.
 */
public class ValidationException extends BusinessException {

    private final Map<String, String> fieldErrors;

    public ValidationException(String message, Map<String, String> fieldErrors) {
        super("VALIDATION_ERROR", message);
        this.fieldErrors = fieldErrors;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }
}
