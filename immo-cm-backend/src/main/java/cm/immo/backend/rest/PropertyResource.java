package cm.immo.backend.rest;

import cm.immo.backend.service.api.PropertyService;
import cm.immo.common.dto.PagedResult;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.exceptions.BusinessException;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/** Endpoint REST — base path: /api/properties */
@Path("/properties")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PropertyResource {

    @Inject private PropertyService propertyService;

    @GET
    @PermitAll
    public Response getAll(@QueryParam("city") String city,
                           @QueryParam("status") PropertyStatus status,
                           @QueryParam("page") @DefaultValue("-1") int page,
                           @QueryParam("pageSize") @DefaultValue("20") int pageSize) {
        if (city != null)   return Response.ok(propertyService.getPropertiesByCity(city)).build();
        if (status != null) return Response.ok(propertyService.getPropertiesByStatus(status)).build();
        if (page >= 0) {
            return Response.ok(propertyService.getAllProperties(page, pageSize)).build();
        }
        return Response.ok(propertyService.getAllProperties()).build();
    }

    @GET @Path("/{id}")
    @PermitAll
    public PropertyDTO getById(@PathParam("id") Long id) throws BusinessException {
        return propertyService.getPropertyById(id);
    }

    @POST
    @RolesAllowed({"ADMIN", "AGENT"})
    public Response create(@Valid PropertyDTO dto) throws BusinessException {
        PropertyDTO created = propertyService.createProperty(dto);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT @Path("/{id}")
    @RolesAllowed({"ADMIN", "AGENT"})
    public PropertyDTO update(@PathParam("id") Long id, @Valid PropertyDTO dto) throws BusinessException {
        return propertyService.updateProperty(id, dto);
    }

    @DELETE @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response delete(@PathParam("id") Long id) throws BusinessException {
        propertyService.deleteProperty(id);
        return Response.noContent().build();
    }

    @PATCH @Path("/{id}/status")
    @RolesAllowed({"ADMIN", "AGENT"})
    public PropertyDTO updateStatus(@PathParam("id") Long id,
                                     @QueryParam("value") PropertyStatus status) throws BusinessException {
        return propertyService.updateStatus(id, status);
    }
}
