package api.cms.adapters.resources;

import api.cms.adapters.services.AllowedRateplansReadService;
import api.cms.domain.AllowedRateplansRead.AllowedRateplansReadResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/cms")
public class AllowedRateplansReadResource {
    @Inject
    AllowedRateplansReadService allowedRateplansReadService;

    @GET
    @Path("/allowedRateplansRead")
    @Tag(name ="AllowedRateplansRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public AllowedRateplansReadResponse allowedRateplansRead(@QueryParam("paymentMethodInd") String paymentMethodInd) {
        AllowedRateplansReadResponse allowedRateplansReadResponse =new AllowedRateplansReadResponse();
        try {
            allowedRateplansReadResponse =allowedRateplansReadService.allowedRateplansReadService(paymentMethodInd);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return allowedRateplansReadResponse;

    }
}
