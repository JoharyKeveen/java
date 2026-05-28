package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractPrepaidDataReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cmi_5.contractprepaiddataread.ContractPrepaidDataReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractPrepaidDataRead {
    @Context
    HttpServerRequest request;
    @Inject
    ContractPrepaidDataReadService contractPrepaidDataReadService;

    @GET
    @Path("/contractPrepaidDataRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractPrepaidDataRead")
    public ContractPrepaidDataReadResponse contractPrepaidDataRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "AddressRead";
        ContractPrepaidDataReadResponse contractPrepaidDataReadResponse= new ContractPrepaidDataReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && coId==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractPrepaidDataReadResponse.setResponseCode(400);
            contractPrepaidDataReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                contractPrepaidDataReadResponse = contractPrepaidDataReadService.contractPrepaidDataReadService(coId, msisdn, request);

                String response = contractPrepaidDataReadResponse.getFaultString();
                Log.writeLog(

                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractPrepaidDataRead",
                        request.host(),
                        request.headers().get("ORIGIN")

                );
            }
            catch (InterruptedException | ExecutionException e ) {
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            }
        }
        return contractPrepaidDataReadResponse;
    }
}
