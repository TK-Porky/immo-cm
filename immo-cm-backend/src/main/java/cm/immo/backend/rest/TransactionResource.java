package cm.immo.backend.rest;

import cm.immo.backend.service.api.TransactionService;
import cm.immo.common.dto.TransactionDTO;
import cm.immo.common.exceptions.BusinessException;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/** Endpoint REST — base path: /api/transactions */
@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {

    @Inject private TransactionService transactionService;

    @GET
    @RolesAllowed({"ADMIN", "AGENT"})
    public List<TransactionDTO> getAll(@QueryParam("clientId") Long clientId,
                                        @QueryParam("propertyId") Long propertyId) {
        if (clientId != null)   return transactionService.getTransactionsByClient(clientId);
        if (propertyId != null) return transactionService.getTransactionsByProperty(propertyId);
        return transactionService.getAllTransactions();
    }

    @GET @Path("/{id}")
    @RolesAllowed({"ADMIN", "AGENT", "CLIENT"})
    public TransactionDTO getById(@PathParam("id") Long id) throws BusinessException {
        return transactionService.getTransactionById(id);
    }

    @POST
    @RolesAllowed({"ADMIN", "AGENT"})
    public Response create(@Valid TransactionDTO dto) throws BusinessException {
        TransactionDTO created = transactionService.createTransaction(dto);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT @Path("/{id}")
    @RolesAllowed({"ADMIN", "AGENT"})
    public TransactionDTO update(@PathParam("id") Long id, @Valid TransactionDTO dto) throws BusinessException {
        return transactionService.updateTransaction(id, dto);
    }

    @DELETE @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response delete(@PathParam("id") Long id) throws BusinessException {
        transactionService.deleteTransaction(id);
        return Response.noContent().build();
    }
}
