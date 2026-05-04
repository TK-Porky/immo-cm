package cm.immo.backend.rest;

import cm.immo.backend.service.api.PropertyService;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.exceptions.BusinessException;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/** REST endpoint — base path: /api/properties */
@Path("/properties")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PropertyResource {

    @Inject private PropertyService propertyService;

    @GET
    public List<PropertyDTO> getAll(@QueryParam("city") String city,
                                    @QueryParam("status") PropertyStatus status) {
        if (city != null)   return propertyService.getPropertiesByCity(city);
        if (status != null) return propertyService.getPropertiesByStatus(status);
        return propertyService.getAllProperties();
    }

    @GET @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        try { return Response.ok(propertyService.getPropertyById(id)).build(); }
        catch (BusinessException e) { return Response.status(404).entity(e.getMessage()).build(); }
    }

    @POST
    public Response create(@Valid PropertyDTO dto) {
        try { return Response.status(201).entity(propertyService.createProperty(dto)).build(); }
        catch (BusinessException e) { return Response.status(400).entity(e.getMessage()).build(); }
    }

    @PUT @Path("/{id}")
    public Response update(@PathParam("id") Long id, @Valid PropertyDTO dto) {
        try { return Response.ok(propertyService.updateProperty(id, dto)).build(); }
        catch (BusinessException e) { return Response.status(404).entity(e.getMessage()).build(); }
    }

    @DELETE @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try { propertyService.deleteProperty(id); return Response.noContent().build(); }
        catch (BusinessException e) { return Response.status(404).entity(e.getMessage()).build(); }
    }

    @PATCH @Path("/{id}/status")
    public Response updateStatus(@PathParam("id") Long id, @QueryParam("value") PropertyStatus status) {
        try { return Response.ok(propertyService.updateStatus(id, status)).build(); }
        catch (BusinessException e) { return Response.status(400).entity(e.getMessage()).build(); }
    }
}
