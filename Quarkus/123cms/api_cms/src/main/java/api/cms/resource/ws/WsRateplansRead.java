package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.RateplansReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;
import com.client.lib.ericsson.ws_cmi_5.rateplansread.RateplansReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsRateplansRead {
    @Context
    HttpServerRequest request;
    @Inject
    RateplansReadService customerReadService;

    @GET
    @Path("/rateplansRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="RateplansRead")
    public RateplansReadResponse rateplansRead(@QueryParam("rpCode") Long rpCode, @QueryParam("msisdn") String msisdn, @QueryParam("rpcodePub") String rpcodePub) throws Exception {
        long start                                      = System.currentTimeMillis();
        ApiError error = new ApiError();
        String action ="RateplansRead";
        RateplansReadResponse rateplansReadResponse     = new RateplansReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) == null && rpcodePub == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            rateplansReadResponse.setResponseCode(400);
            rateplansReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn                                          = MsisdnHelper.msisdn32To261(msisdn);
                rateplansReadResponse = customerReadService.rateplansRead(rpCode, msisdn, rpcodePub, request);
                String response = rateplansReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        rateplansReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "RateplansRead",
                        request.host(),
                        request.headers().get("ORIGIN")

                );

            } catch (InterruptedException | ExecutionException e) {
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error, action);

            }
        }

        return rateplansReadResponse;
    }
}
