package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.CustomerInfoWriteService;
import core.ResponseCode;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.cms.models.ModCustomerInfoWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsCustomerInfoWrite {
    @Context
    HttpServerRequest request;


    @Inject
    CustomerInfoWriteService customerInfoWriteService;

    @POST
    @Path("/customerInfoWrite")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "CustomerInfoWrite")
    public WsReponse customerInfoWrite (ModCustomerInfoWrite modCustomerInfoWrite) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "customerInfoWrite";
        WsReponse customerInfoWrite = new WsReponse();

        if(modCustomerInfoWrite==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            customerInfoWrite.setResponseCode(400);
            customerInfoWrite.setFaultString("Invalid Parameter");
        }
        else {
            try {
                customerInfoWrite = customerInfoWriteService.customerInfoWriteServices(modCustomerInfoWrite, request);

                String response = customerInfoWrite.getFaultString();
                Log.writeLog(
                        request,
                        customerInfoWrite.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "CustomerInfoWrite",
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
        return customerInfoWrite;
    }
}
