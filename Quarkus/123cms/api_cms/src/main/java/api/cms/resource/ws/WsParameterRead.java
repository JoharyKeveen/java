package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ParameterReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cmi_5.parameterread.ParameterReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsParameterRead {
    @Context
    HttpServerRequest request;
    @Inject
    ParameterReadService parameterReadService;

    @GET
    @Path("/parameterRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ParameterRead")
    public ParameterReadResponse parameterRead (@QueryParam("msisdn") String msisdn,@QueryParam("coId") Long coId,  @QueryParam("sncode") Long sncode, @QueryParam("profileId") Long profileId) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="ParameterRead";
        ParameterReadResponse parameterReadResponse=new ParameterReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && coId==null && sncode==null && profileId==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            parameterReadResponse.setResponseCode(400);
            parameterReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                parameterReadResponse = parameterReadService.parameterRead(msisdn, coId, sncode, profileId,request);
                String response = parameterReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        parameterReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ParameterRead",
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
        return parameterReadResponse;
    }
}
