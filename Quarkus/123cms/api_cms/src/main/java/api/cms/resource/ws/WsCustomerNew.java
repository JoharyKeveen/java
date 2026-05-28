package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.CustomerNewService;
import com.client.lib.cms.models.ModCustomerNew;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsCustomerNew {
    @Context
    HttpServerRequest request;


    @Inject
    CustomerNewService customerNewService;

    @POST
    @Path("/customerNew")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "CustomerNew")
    public WsReponse customerNewResource (String msisdn, ModCustomerNew modCustomerNew) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "CustomerNew";
        WsReponse customerNew = new WsReponse();

        if(msisdn== null && modCustomerNew==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            customerNew.setResponseCode(400);
            customerNew.setFaultString("Invalid Parameter");
        }
        else {
            try {
                customerNew = customerNewService.customerNewResponseService(msisdn,modCustomerNew,request);

                String response = customerNew.getFaultString();
                Log.writeLog(
                        request,
                        customerNew.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "CustomerNew",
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
        return customerNew;
    }
}
