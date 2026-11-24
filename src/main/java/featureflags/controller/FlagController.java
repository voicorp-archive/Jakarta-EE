package featureflags.controller;

import featureflags.dto.GetFlagResponse;
import featureflags.dto.PatchFlagRequest;
import featureflags.dto.PutFlagRequest;
import featureflags.exception.ConflictException;
import featureflags.exception.NotAllowedException;
import featureflags.model.FeatureFlag;
import featureflags.model.FlagFilter;
import featureflags.security.SecurityRoles;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.util.List;
import java.util.UUID;

@Path("/projects/{projectId}/flags")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
@RolesAllowed({SecurityRoles.ADMIN, SecurityRoles.USER})
public class FlagController {

    @Inject
    private FeatureFlagService featureFlagService;

    @Inject
    private ProjectService projectService;

    @GET
    public List<GetFlagResponse> getFlags(@PathParam("projectId") UUID projectId) {
        try {
            return featureFlagService.findAllByProject(projectId, new FlagFilter()).stream().map(GetFlagResponse::from).toList();
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        }
    }

    @GET
    @Path("/{id}")
    public GetFlagResponse getFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id) {
        try {
            return GetFlagResponse.from(featureFlagService.find(projectId, id));
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        } catch (NotAllowedException e) {
            throw new ForbiddenException(e);
        }
    }

    @PUT
    @Path("/{id}")
    public Response putFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id,
                            @NotNull PutFlagRequest request, @Context UriInfo uriInfo) {
        try {
            boolean replaced = featureFlagService.replace(request.toFlag(id, projectService.find(projectId)));
            return replaced ? Response.noContent().build() : Response.created(uriInfo.getAbsolutePath()).build();
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        } catch (ConflictException e) {
            throw new ClientErrorException(Response.Status.CONFLICT, e);
        } catch (NotAllowedException e) {
            throw new ForbiddenException(e);
        }
    }

    @PATCH
    @Path("/{id}")
    public void patchFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id,
                          @NotNull PatchFlagRequest request) {
        try {
            FeatureFlag flag = featureFlagService.find(projectId, id);
            request.applyTo(flag);
            featureFlagService.update(flag);
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        } catch (NotAllowedException e) {
            throw new ForbiddenException(e);
        }
    }

    @DELETE
    @Path("/{id}")
    public void deleteFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id) {
        try {
            featureFlagService.delete(featureFlagService.find(projectId, id).getId());
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        } catch (NotAllowedException e) {
            throw new ForbiddenException(e);
        }
    }

}
