package cm.immo.backend.rest;

import cm.immo.backend.service.api.AgentService;
import cm.immo.common.dto.AgentDTO;
import cm.immo.common.exceptions.BusinessException;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/** Endpoint REST — base path: /api/agents */
@Path("/agents")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AgentResource {

    @Inject private AgentService agentService;

    @GET
    @RolesAllowed({"ADMIN", "AGENT"})
    public List<AgentDTO> getAll() {
        return agentService.getAllAgents();
    }

    @GET @Path("/{id}")
    @RolesAllowed({"ADMIN", "AGENT"})
    public AgentDTO getById(@PathParam("id") Long id) throws BusinessException {
        return agentService.getAgentById(id);
    }

    @POST
    @RolesAllowed("ADMIN")
    public Response create(@Valid AgentDTO dto) throws BusinessException {
        AgentDTO created = agentService.createAgent(dto);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT @Path("/{id}")
    @RolesAllowed("ADMIN")
    public AgentDTO update(@PathParam("id") Long id, @Valid AgentDTO dto) throws BusinessException {
        return agentService.updateAgent(id, dto);
    }

    @DELETE @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response delete(@PathParam("id") Long id) throws BusinessException {
        agentService.deleteAgent(id);
        return Response.noContent().build();
    }
}
