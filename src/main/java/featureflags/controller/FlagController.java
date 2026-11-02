package featureflags.controller;

import featureflags.dto.GetFlagResponse;
import featureflags.dto.PatchFlagRequest;
import featureflags.dto.PutFlagRequest;
import featureflags.model.FeatureFlag;
import featureflags.service.FeatureFlagService;
import featureflags.service.ProjectService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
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
public class FlagController {

    @Inject
    private FeatureFlagService featureFlagService;

    @Inject
    private ProjectService projectService;

    @GET
    public List<GetFlagResponse> getFlags(@PathParam("projectId") UUID projectId) {
        return featureFlagService.findAllByProject(projectId).stream().map(GetFlagResponse::from).toList();
    }

    @GET
    @Path("/{id}")
    public GetFlagResponse getFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id) {
        return GetFlagResponse.from(featureFlagService.find(projectId, id));
    }

    @PUT
    @Path("/{id}")
    public Response putFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id,
                            @NotNull PutFlagRequest request, @Context UriInfo uriInfo) {
        featureFlagService.create(request.toFlag(id, projectService.find(projectId)));
        return Response.created(uriInfo.getAbsolutePath()).build();
    }

    @PATCH
    @Path("/{id}")
    public void patchFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id,
                          @NotNull PatchFlagRequest request) {
        FeatureFlag flag = featureFlagService.find(projectId, id);
        request.applyTo(flag);
        featureFlagService.update(flag);
    }

    @DELETE
    @Path("/{id}")
    public void deleteFlag(@PathParam("projectId") UUID projectId, @PathParam("id") UUID id) {
        featureFlagService.delete(featureFlagService.find(projectId, id).getId());
    }

}
