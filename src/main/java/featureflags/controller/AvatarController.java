package featureflags.controller;

import featureflags.service.AvatarService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.io.IOException;
import java.util.UUID;

@Path("/users/{userId}/avatar")
@Produces("image/png")
@Consumes("image/png")
@RequestScoped
public class AvatarController {

    @Inject
    private AvatarService avatarService;

    @GET
    public byte[] getAvatar(@PathParam("userId") UUID userId) throws IOException {
        return avatarService.find(userId);
    }

    @PUT
    public Response putAvatar(@PathParam("userId") UUID userId, byte[] avatar, @Context UriInfo uriInfo)
            throws IOException {
        avatarService.create(userId, avatar);
        return Response.created(uriInfo.getAbsolutePath()).build();
    }

    @PATCH
    public void patchAvatar(@PathParam("userId") UUID userId, byte[] avatar) throws IOException {
        avatarService.update(userId, avatar);
    }

    @DELETE
    public void deleteAvatar(@PathParam("userId") UUID userId) throws IOException {
        avatarService.delete(userId);
    }

}
