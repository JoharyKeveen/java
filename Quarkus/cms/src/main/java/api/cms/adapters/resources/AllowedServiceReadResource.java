package api.cms.adapters.resources;

import api.cms.domain.AllowedServiceRead.AllowedServicesReadResponse;
import api.cms.adapters.services.AllowedServiceReadService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/cms")
public class AllowedServiceReadResource {

    @Inject
    AllowedServiceReadService allowedServicesReadService;

    @GET
    @Path("/allowedServicesRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="AllowedServicesRead")
    public AllowedServicesReadResponse allowedServicesRead(@QueryParam("rpCode") Long rpCode, @QueryParam("adrType") Long rpVscode) {
        AllowedServicesReadResponse allowedServicesReadResponse = new AllowedServicesReadResponse();
        try {
            allowedServicesReadResponse = allowedServicesReadService.allowedServicesReadService(rpCode, rpVscode);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return allowedServicesReadResponse;
    }

}
