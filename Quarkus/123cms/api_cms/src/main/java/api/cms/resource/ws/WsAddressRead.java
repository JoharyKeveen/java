package api.cms.resource.ws;


import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.AddressReadService;
import com.client.lib.ericsson.ws_cil_5.addressread.AddressReadResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsAddressRead {
    @Context
    HttpServerRequest request;

    @Inject
    AddressReadService addressReadService;

    @GET
    @Path("/addressRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "AddressRead")

    public AddressReadResponse addressRead(@QueryParam("msisdn") String msisdn, @QueryParam("csId") Long csId) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        AddressReadResponse addressReadResponse=new AddressReadResponse();
        String action = "AddressRead";
        if (MsisdnHelper.msisdn32To261(msisdn)==null && csId==null){
                error.setCode(400);
                error.setMessage("Bad Request");
                error.setReason("Invalid Parameter");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
                addressReadResponse.setResponseCode(400);
                addressReadResponse.setFaultString("Invalid Parameter");
        }
        else{
            try{
                msisdn                          = MsisdnHelper.msisdn32To261(msisdn);
                addressReadResponse = addressReadService.addressReadService(msisdn,csId,request);
                String response= addressReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "AddressRead",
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
        return addressReadResponse;
    }

}
