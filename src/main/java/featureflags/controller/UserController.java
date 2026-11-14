package featureflags.controller;

import featureflags.dto.GetUserResponse;
import featureflags.dto.PutUserRequest;
import featureflags.dto.RegisterUserRequest;
import featureflags.exception.ConflictException;
import featureflags.exception.InvalidDataException;
import featureflags.exception.NotAllowedException;
import featureflags.model.User;
import featureflags.security.SecurityRoles;
import featureflags.service.UserService;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
@RolesAllowed({SecurityRoles.ADMIN, SecurityRoles.USER})
public class UserController {

    @Inject
    private UserService userService;

    @POST
    @PermitAll
    public Response register(@NotNull RegisterUserRequest request, @Context UriInfo uriInfo) {
        try {
            User user = userService.register(request.login(), request.displayName(), request.password());
            return Response.created(uriInfo.getAbsolutePathBuilder().path(user.getId().toString()).build())
                    .entity(GetUserResponse.from(user))
                    .build();
        } catch (InvalidDataException e) {
            throw new BadRequestException(e);
        } catch (ConflictException e) {
            throw new ClientErrorException(Response.Status.CONFLICT, e);
        }
    }

    @GET
    @RolesAllowed(SecurityRoles.ADMIN)
    public List<GetUserResponse> getUsers() {
        return userService.findAll().stream().map(GetUserResponse::from).toList();
    }

    @GET
    @Path("/{id}")
    public GetUserResponse getUser(@PathParam("id") UUID id) {
        try {
            return GetUserResponse.from(userService.find(id));
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        } catch (NotAllowedException e) {
            throw new ForbiddenException(e);
        }
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed(SecurityRoles.ADMIN)
    public Response putUser(@PathParam("id") UUID id, @NotNull PutUserRequest request, @Context UriInfo uriInfo) {
        boolean replaced = userService.replace(request.toUser(id, LocalDate.now()));
        return replaced ? Response.noContent().build() : Response.created(uriInfo.getAbsolutePath()).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed(SecurityRoles.ADMIN)
    public void deleteUser(@PathParam("id") UUID id) throws IOException {
        try {
            userService.delete(id);
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        }
    }

}
