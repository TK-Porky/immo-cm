package cm.immo.backend.rest;

import cm.immo.backend.service.api.ClientService;
import cm.immo.common.dto.ClientDTO;
import cm.immo.common.exceptions.BusinessException;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/** Endpoint REST — base path: /api/clients */
@Path("/clients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClientResource {

    @Inject private ClientService clientService;

    @GET
    @RolesAllowed({"ADMIN", "AGENT"})
    public List<ClientDTO> getAll() {
        return clientService.getAllClients();
    }

    @GET @Path("/{id}")
    @RolesAllowed({"ADMIN", "AGENT", "CLIENT"})
    public ClientDTO getById(@PathParam("id") Long id) throws BusinessException {
        return clientService.getClientById(id);
    }

    @POST
    @RolesAllowed({"ADMIN", "AGENT"})
    public Response create(@Valid ClientDTO dto) throws BusinessException {
        ClientDTO created = clientService.createClient(dto);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT @Path("/{id}")
    @RolesAllowed({"ADMIN", "AGENT"})
    public ClientDTO update(@PathParam("id") Long id, @Valid ClientDTO dto) throws BusinessException {
        return clientService.updateClient(id, dto);
    }

    @DELETE @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response delete(@PathParam("id") Long id) throws BusinessException {
        clientService.deleteClient(id);
        return Response.noContent().build();
    }
}
