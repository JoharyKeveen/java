package api.cms.resource.ws;


import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.CustomerInfoReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.customerinforead.CustomerInfoReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsCustomerInfoRead {
    @Context
    HttpServerRequest request;
    @Inject
    CustomerInfoReadService customerInfoReadService;

    @GET
    @Path("/customerInfoRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "CustomerInfoRead")
    public CustomerInfoReadResponse customerInfoRead(@QueryParam("msisdn") String msisdn, @QueryParam("csId") Long csId) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "CustomerInfoRead";
        CustomerInfoReadResponse customerInfoReadResponse= new CustomerInfoReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && csId == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            customerInfoReadResponse.setResponseCode(400);
            customerInfoReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                customerInfoReadResponse = customerInfoReadService.customerInfoRead(msisdn, csId,  request);

                String response = customerInfoReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        customerInfoReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "CustomerInfoRead",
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
        return customerInfoReadResponse;
    }

}
