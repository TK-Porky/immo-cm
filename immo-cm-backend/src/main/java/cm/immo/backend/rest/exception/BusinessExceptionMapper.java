package cm.immo.backend.rest.exception;

import cm.immo.common.dto.ErrorResponse;
import cm.immo.common.exceptions.BusinessException;
import cm.immo.common.exceptions.EntityNotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Intercepte les BusinessException et retourne une réponse JSON structurée.
 * EntityNotFoundException → 404 ; autres BusinessException → 400.
 */
@Provider
public class BusinessExceptionMapper implements ExceptionMapper<BusinessException> {

    @Override
    public Response toResponse(BusinessException ex) {
        Response.Status status = (ex instanceof EntityNotFoundException)
                ? Response.Status.NOT_FOUND
                : Response.Status.BAD_REQUEST;

        ErrorResponse error = new ErrorResponse(ex.getErrorCode(), ex.getMessage());
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(error)
                .build();
    }
}
