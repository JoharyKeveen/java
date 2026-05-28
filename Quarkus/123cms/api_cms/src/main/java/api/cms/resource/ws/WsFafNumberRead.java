package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.FafNumberReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cmi_5.fafnumberread.FafNumberReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsFafNumberRead {

    @Context
    HttpServerRequest request;
    @Inject
    FafNumberReadService fafNumberReadService;

    @GET
    @Path("/fafNumberRead")
    @Tag(name = "FafNumberRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public FafNumberReadResponse fafNumberRead(@QueryParam("msisdn") String msisdn,@QueryParam("coId") Long coId) throws Exception {
        long start                                       = System.currentTimeMillis();
        StringJoiner builder                             = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="FafNumberRead";
        FafNumberReadResponse fafNumberReadResponse= new FafNumberReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && coId==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            fafNumberReadResponse.setResponseCode(400);
            fafNumberReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                fafNumberReadResponse = fafNumberReadService.fafNumberRead(msisdn, coId, request);
                String response = fafNumberReadResponse.getFaultString();

                Log.writeLog(
                        request,
                        fafNumberReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "FafNumberRead",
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
        return fafNumberReadResponse;
    }

}
