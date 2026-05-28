package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.AllowedServicesReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.allowedservicesread.AllowedServicesReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsAllowedServicesRead {
    @Context
    HttpServerRequest request;

    @Inject
    AllowedServicesReadService allowedServicesReadService;

    @GET
    @Path("/allowedServicesRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="AllowedServicesRead")
    public AllowedServicesReadResponse allowedServicesRead(@QueryParam("rpCode") Long rpCode, @QueryParam("msisdn") String msisdn, @QueryParam("adrType") Long rpVscode) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="AllowedServicesRead";
        AllowedServicesReadResponse allowedServicesReadResponse = new AllowedServicesReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && rpCode==null && rpVscode==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            allowedServicesReadResponse.setResponseCode(400);
            allowedServicesReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                allowedServicesReadResponse = allowedServicesReadService.allowedServicesReadService(rpCode, msisdn, rpVscode, request);

                String response = allowedServicesReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "AllowedServicesRead",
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
        return allowedServicesReadResponse;

    }

}
