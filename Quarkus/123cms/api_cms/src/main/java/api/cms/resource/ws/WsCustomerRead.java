package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.CustomerReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.customerread.CustomerReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsCustomerRead {
    @Context
    HttpServerRequest request;
    @Inject
    CustomerReadService customerReadService;

    @GET
    @Path("/customerRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="CustomerRead")
    public CustomerReadResponse customerRead(@QueryParam("csId") Long csId, @QueryParam("msisdn") String msisdn) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "CustomerRead";
        CustomerReadResponse customerReadResponse = new CustomerReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && csId == null) {
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            customerReadResponse.setResponseCode(400);
            customerReadResponse.setFaultString("Invalid Parameter");
        }
        else{
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                customerReadResponse = customerReadService.customerRead(csId, msisdn,  request);

                String response = customerReadResponse.getFaultString();


                Log.writeLog(

                        request,
                        customerReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "customerRead",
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
        }

        return customerReadResponse;
    }
}
