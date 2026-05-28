package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractServiceParametersHistoryReadService;

import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread.ContractServiceParametersHistoryReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractServiceParametersHistoryRead {
    @Context
    HttpServerRequest request;
    @Inject
    ContractServiceParametersHistoryReadService contractServiceParametersHistoryReadService;

    @GET
    @Path("/contractServiceParametersHistoryRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractServiceParametersHistoryRead")
    public ContractServiceParametersHistoryReadResponse contractServiceParametersHistoryRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn, @QueryParam("sncode") Long sncode, @QueryParam("profileId") Long profileId) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "ContractServiceParametersHistoryRead";
        ContractServiceParametersHistoryReadResponse contractServiceParametersHistoryReadResponse= new ContractServiceParametersHistoryReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && coId == null && sncode == null && profileId == null ){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractServiceParametersHistoryReadResponse.setResponseCode(400);
            contractServiceParametersHistoryReadResponse.setFaultString("Invalid Parameter");
        }
        else{
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);

                contractServiceParametersHistoryReadResponse = contractServiceParametersHistoryReadService.contractServiceParametersHistoryReadService(coId, msisdn, sncode, profileId, request);
                String response = contractServiceParametersHistoryReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractServiceParametersHistoryRead",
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
        return contractServiceParametersHistoryReadResponse;
    }
}
