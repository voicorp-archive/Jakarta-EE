package featureflags.controller;

import featureflags.exception.NotAllowedException;
import featureflags.security.SecurityRoles;
import featureflags.service.AvatarService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.GET;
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
@RolesAllowed({SecurityRoles.ADMIN, SecurityRoles.USER})
public class AvatarController {

    @Inject
    private AvatarService avatarService;

    @GET
    public byte[] getAvatar(@PathParam("userId") UUID userId) throws IOException {
        try {
            return avatarService.find(userId);
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        }
    }

    @PUT
    public Response putAvatar(@PathParam("userId") UUID userId, byte[] avatar, @Context UriInfo uriInfo)
            throws IOException {
        try {
            boolean replaced = avatarService.replace(userId, avatar);
            return replaced ? Response.noContent().build() : Response.created(uriInfo.getAbsolutePath()).build();
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        } catch (NotAllowedException e) {
            throw new ForbiddenException(e);
        }
    }

    @DELETE
    public void deleteAvatar(@PathParam("userId") UUID userId) throws IOException {
        try {
            avatarService.delete(userId);
        } catch (featureflags.exception.NotFoundException e) {
            throw new NotFoundException(e);
        } catch (NotAllowedException e) {
            throw new ForbiddenException(e);
        }
    }

}
