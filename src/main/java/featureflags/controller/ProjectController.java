package featureflags.controller;

import featureflags.dto.GetProjectResponse;
import featureflags.dto.PatchProjectRequest;
import featureflags.dto.PutProjectRequest;
import featureflags.model.Project;
import featureflags.security.SecurityRoles;
import featureflags.service.ProjectService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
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

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Path("/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
@RolesAllowed({SecurityRoles.ADMIN, SecurityRoles.USER})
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
        try {
            return GetProjectResponse.from(projectService.find(id));
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        }
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed(SecurityRoles.ADMIN)
    public Response putProject(@PathParam("id") UUID id, @NotNull PutProjectRequest request,
                               @Context UriInfo uriInfo) {
        boolean replaced = projectService.replace(request.toProject(id, LocalDate.now()));
        return replaced ? Response.noContent().build() : Response.created(uriInfo.getAbsolutePath()).build();
    }

    @PATCH
    @Path("/{id}")
    @RolesAllowed(SecurityRoles.ADMIN)
    public void patchProject(@PathParam("id") UUID id, @NotNull PatchProjectRequest request) {
        try {
            Project project = projectService.find(id);
            request.applyTo(project);
            projectService.update(project);
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        }
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed(SecurityRoles.ADMIN)
    public void deleteProject(@PathParam("id") UUID id) {
        try {
            projectService.delete(id);
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        }
    }

}
