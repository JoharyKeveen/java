package api.cms.adapters.resources;

import api.cms.adapters.services.ContractSearchService;
import api.cms.adapters.services.clients.lib.MsisdnHelper;
import api.cms.domain.ContractsSearchService.ContractsListpartResponse;
import api.cms.domain.ContractsSearchService.ContractsSearchResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;


@Path("/cms")
public class ContractSearchResource {
    @Inject
    ContractSearchService contractsSearchService;

    @GET
    @Path("/contractsSearch")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ContractsSearch")
    public ContractsSearchResponse contractsSearch(@QueryParam("csIdPub") String csIdPub, @QueryParam("msisdn") String msisdn, @QueryParam("stmedno") String stmedno,
                                                   @QueryParam("csId") Long csId, @QueryParam("coStatus") Long coStatus, @QueryParam("srchCount") Long srchCount,
                                                   @QueryParam("dirnum") String dirnum, @QueryParam("searcher") String searcher, @QueryParam("adrEmail") String adrEmail) {

        ContractsSearchResponse contractsSearchResponse = new ContractsSearchResponse();

        if(csIdPub == null && MsisdnHelper.msisdn32To261(msisdn)==null && stmedno==null && csId==null&& coStatus==null&& srchCount==null&& dirnum==null&& searcher==null&& adrEmail==null){
            contractsSearchResponse.setResponseCode(400);
            contractsSearchResponse.setFaultString("Bad Request");
        }
        else {
            try {
                contractsSearchResponse = contractsSearchService.contractsSearch(csIdPub, msisdn, stmedno, csId, coStatus, srchCount, dirnum, searcher, adrEmail);
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
        return contractsSearchResponse;

    }

}
