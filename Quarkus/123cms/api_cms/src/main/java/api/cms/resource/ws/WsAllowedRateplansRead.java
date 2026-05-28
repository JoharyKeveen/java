package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.AllowedRateplansReadService;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.addressread.AddressReadResponse;
import com.client.lib.ericsson.ws_cil_5.allowedrateplansread.AllowedRateplansReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsAllowedRateplansRead {
    @Context
    HttpServerRequest request;
    @Inject
    AllowedRateplansReadService allowedRateplansReadService;

    @GET
    @Path("/allowedRateplansRead")
    @Tag(name ="AllowedRateplansRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public AllowedRateplansReadResponse allowedRateplansRead(@QueryParam("msisdn") String msisdn,@QueryParam("paymentMethodInd") String paymentMethodInd) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="AllowedRateplansRead";
        AllowedRateplansReadResponse allowedRateplansReadResponse =new AllowedRateplansReadResponse();

        if (MsisdnHelper.msisdn32To261(msisdn)==null && paymentMethodInd==null){
            error.setCode(400);
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            allowedRateplansReadResponse.setResponseCode(400);
            allowedRateplansReadResponse.setFaultString("Invalid Parameter");
        }
        try {
            msisdn                          = MsisdnHelper.msisdn32To261(msisdn);
            allowedRateplansReadResponse =allowedRateplansReadService.allowedRateplansReadService(msisdn,paymentMethodInd,request);

            String response= allowedRateplansReadResponse.getFaultString();

            Log.writeLog(
                    request,
                    null,
                    start,
                    response,
                    request.response().getStatusCode(),
                    "AllowedRateplansRead",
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

        return allowedRateplansReadResponse;

    }
}
