package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.BalancesReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.balancesread.BalancesReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;


@Path("/cms")
public class WsBalancesRead {
    @Context
    HttpServerRequest request;

    @Inject
    BalancesReadService balancesReadService;

    @GET
    @Path("/balancesRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="BalancesRead")
    public BalancesReadResponse balancesRead(@QueryParam("msisdn") String msisdn,@QueryParam("coId") Long coId) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="BalancesRead";
        BalancesReadResponse balancesReadResponse = new BalancesReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && coId==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            balancesReadResponse.setResponseCode(400);
            balancesReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                balancesReadResponse = balancesReadService.balancesReadService(msisdn, coId, request);


                String response = balancesReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "BalancesRead",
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
        return balancesReadResponse;

    }
}
