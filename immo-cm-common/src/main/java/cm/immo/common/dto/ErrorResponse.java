package cm.immo.common.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Enveloppe JSON standard pour les réponses d'erreur REST.
 * Utilisée par les ExceptionMapper JAX-RS.
 */
public class ErrorResponse implements Serializable {

    private String errorCode;
    private String message;
    private LocalDateTime timestamp;
    private Map<String, String> fieldErrors; // null si pas d'erreurs de validation

    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(String errorCode, String message) {
        this();
        this.errorCode = errorCode;
        this.message = message;
    }

    public ErrorResponse(String errorCode, String message, Map<String, String> fieldErrors) {
        this(errorCode, message);
        this.fieldErrors = fieldErrors;
    }

    // ── Accessors ───────────────────────────────────────────────────────────

    public String getErrorCode()                          { return errorCode; }
    public void setErrorCode(String errorCode)            { this.errorCode = errorCode; }
    public String getMessage()                            { return message; }
    public void setMessage(String message)                { this.message = message; }
    public LocalDateTime getTimestamp()                    { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp)      { this.timestamp = timestamp; }
    public Map<String, String> getFieldErrors()           { return fieldErrors; }
    public void setFieldErrors(Map<String, String> fe)    { this.fieldErrors = fe; }
}
