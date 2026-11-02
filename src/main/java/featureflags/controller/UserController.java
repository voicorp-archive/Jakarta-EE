package featureflags.controller;

import featureflags.dto.GetUserResponse;
import featureflags.dto.PutUserRequest;
import featureflags.service.UserService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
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
public class UserController {

    @Inject
    private UserService userService;

    @GET
    public List<GetUserResponse> getUsers() {
        return userService.findAll().stream().map(GetUserResponse::from).toList();
    }

    @GET
    @Path("/{id}")
    public GetUserResponse getUser(@PathParam("id") UUID id) {
        return GetUserResponse.from(userService.find(id));
    }

    @PUT
    @Path("/{id}")
    public Response putUser(@PathParam("id") UUID id, @NotNull PutUserRequest request, @Context UriInfo uriInfo) {
        userService.create(request.toUser(id, LocalDate.now()));
        return Response.created(uriInfo.getAbsolutePath()).build();
    }

    @DELETE
    @Path("/{id}")
    public void deleteUser(@PathParam("id") UUID id) throws IOException {
        userService.delete(id);
    }

}
