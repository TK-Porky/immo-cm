package cm.immo.backend.rest.exception;

import cm.immo.common.dto.ErrorResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Intercepte les ConstraintViolationException (Bean Validation)
 * et retourne un HTTP 422 avec les erreurs par champ.
 */
@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException ex) {
        Map<String, String> fieldErrors = ex.getConstraintViolations().stream()
                .collect(Collectors.toMap(
                        v -> extractFieldName(v),
                        ConstraintViolation::getMessage,
                        (a, b) -> a + "; " + b  // fusionner les messages multiples pour un même champ
                ));

        ErrorResponse error = new ErrorResponse("VALIDATION_ERROR",
                "Erreur de validation des données.", fieldErrors);

        return Response.status(422)
                .type(MediaType.APPLICATION_JSON)
                .entity(error)
                .build();
    }

    /** Extrait le nom du champ depuis le property path de la violation. */
    private String extractFieldName(ConstraintViolation<?> violation) {
        String path = violation.getPropertyPath().toString();
        // Le path contient souvent "methodName.paramName.fieldName" — on prend le dernier segment
        int lastDot = path.lastIndexOf('.');
        return lastDot >= 0 ? path.substring(lastDot + 1) : path;
    }
}
