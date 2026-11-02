package featureflags.controller;

import featureflags.dto.GetProjectResponse;
import featureflags.dto.PatchProjectRequest;
import featureflags.dto.PutProjectRequest;
import featureflags.model.Project;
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

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Path("/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class ProjectController {

    @Inject
    private ProjectService projectService;

    @GET
    public List<GetProjectResponse> getProjects() {
        return projectService.findAll().stream().map(GetProjectResponse::from).toList();
    }

    @GET
    @Path("/{id}")
    public GetProjectResponse getProject(@PathParam("id") UUID id) {
        return GetProjectResponse.from(projectService.find(id));
    }

    @PUT
    @Path("/{id}")
    public Response putProject(@PathParam("id") UUID id, @NotNull PutProjectRequest request,
                               @Context UriInfo uriInfo) {
        projectService.create(request.toProject(id, LocalDate.now()));
        return Response.created(uriInfo.getAbsolutePath()).build();
    }

    @PATCH
    @Path("/{id}")
    public void patchProject(@PathParam("id") UUID id, @NotNull PatchProjectRequest request) {
        Project project = projectService.find(id);
        request.applyTo(project);
        projectService.update(project);
    }

    @DELETE
    @Path("/{id}")
    public void deleteProject(@PathParam("id") UUID id) {
        projectService.delete(id);
    }

}
