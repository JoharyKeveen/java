package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractServiceParametersReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractserviceparametersread.ContractServiceParametersReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;


import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractServiceParametersRead {
    @Context
    HttpServerRequest request;
    @Inject
    ContractServiceParametersReadService contractServiceParametersReadService;

    @GET
    @Path("/contractServiceParametersRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractServiceParametersRead")
    public ContractServiceParametersReadResponse contractServiceParametersRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn, @QueryParam("sncode") Long sncode, @QueryParam("profileId") Long profileId, @QueryParam("spcode") Long spcode) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "contractServiceParametersRead";
        ContractServiceParametersReadResponse contractServiceParametersReadResponse=new ContractServiceParametersReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && coId == null && sncode == null && spcode == null && profileId == null ){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractServiceParametersReadResponse.setResponseCode(400);
            contractServiceParametersReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                contractServiceParametersReadResponse = contractServiceParametersReadService.contractServiceParametersReadService(coId, msisdn, sncode, profileId, spcode,  request);
                String response = contractServiceParametersReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractServiceParametersRead",
                        request.host(),
                        request.headers().get("ORIGIN")

                );
            }
            catch (InterruptedException | ExecutionException e){
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            }
        }
        return contractServiceParametersReadResponse;
    }
}
