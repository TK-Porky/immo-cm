package cm.immo.backend.rest.exception;

import cm.immo.common.dto.ErrorResponse;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Filet de sécurité — intercepte toutes les exceptions non gérées.
 * Retourne un HTTP 500 avec un message générique (pas de stack trace exposée).
 */
@Provider
public class GenericExceptionMapper implements ExceptionMapper<Exception> {

    private static final Logger LOG = Logger.getLogger(GenericExceptionMapper.class.getName());

    @Override
    public Response toResponse(Exception ex) {
        LOG.log(Level.SEVERE, "Erreur interne non gérée", ex);

        ErrorResponse error = new ErrorResponse("INTERNAL_ERROR",
                "Une erreur interne est survenue. Veuillez réessayer plus tard.");

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .type(MediaType.APPLICATION_JSON)
                .entity(error)
                .build();
    }
}
