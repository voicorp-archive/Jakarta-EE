package featureflags.controller;

import featureflags.dto.GetFlagResponse;
import featureflags.security.SecurityRoles;
import featureflags.service.FeatureFlagService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/flags")
@Produces(MediaType.APPLICATION_JSON)
@RequestScoped
@RolesAllowed({SecurityRoles.ADMIN, SecurityRoles.USER})
public class AllFlagsController {

    @Inject
    private FeatureFlagService featureFlagService;

    @GET
    public List<GetFlagResponse> getFlags() {
        return featureFlagService.findAll().stream().map(GetFlagResponse::from).toList();
    }

}
