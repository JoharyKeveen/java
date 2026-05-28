package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractBundleReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractbundleread.ContractBundleReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractBundleRead {

    @Context
    HttpServerRequest request;
    @Inject
    ContractBundleReadService contractBundleReadService;

    @GET
    @Path("/contractBundleRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractBundleRead")
    public ContractBundleReadResponse contractBundleRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="ContractBundleRead";
        ContractBundleReadResponse contractBundleReadResponse = new ContractBundleReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && coId==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractBundleReadResponse.setResponseCode(400);
            contractBundleReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                contractBundleReadResponse = contractBundleReadService.contractBundleReadService(coId, msisdn, request);

                String response = contractBundleReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractBundleRead",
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
        return contractBundleReadResponse;

    }
}
