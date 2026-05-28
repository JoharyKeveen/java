package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractInfoReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractinforead.ContractInfoReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractInfoRead {
    @Context
    HttpServerRequest request;
    @Inject
    ContractInfoReadService contractInfoReadService;

    @GET
    @Path("/contractInfoRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractInfoRead")
    public ContractInfoReadResponse contractInfoRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="ContractInfoRead";
        ContractInfoReadResponse contractInfoReadResponse = new ContractInfoReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && coId==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractInfoReadResponse.setResponseCode(400);
            contractInfoReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                contractInfoReadResponse = contractInfoReadService.contractInfoReadService(msisdn, coId, request);

                String response = contractInfoReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractInfoRead",
                        request.host(),
                        request.headers().get("ORIGIN")
                );
            }
            catch (InterruptedException | ExecutionException e){
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error, action);
            }
        }
        return contractInfoReadResponse;
    }
}