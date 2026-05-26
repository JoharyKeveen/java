package api.cms.adapters.resources;

import api.cms.adapters.services.ContractReadService;
import api.cms.adapters.services.clients.lib.MsisdnHelper;
import api.cms.domain.ContractRead.ContractReadResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/cms")
public class ContractReadResource {
    @Inject
    ContractReadService contractReadService;

    @GET
    @Path("/contractRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ContractRead")
    public ContractReadResponse contractRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn) {
        ContractReadResponse contractReadResponse = new ContractReadResponse();
        if(MsisdnHelper.msisdn32To261(msisdn) ==null && coId == null){
            contractReadResponse.setResponseCode(400);
            contractReadResponse.setFaultString("Invalid Parameter");

        }else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                if(coId==null)
                {
                    contractReadResponse = contractReadService.contractReadServiceCoId(coId);
                }
                else
                {
                    contractReadResponse = contractReadService.contractReadServiceMsisdn(msisdn);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return contractReadResponse;
    }
}
