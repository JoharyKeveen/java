package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.CustomerCreateService;
import com.client.lib.cms.models.ModCustomerCreate;
import com.client.lib.ericsson.ws_cil_5.customercreate.CustomerCreateResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsCustomerCreate {
    @Context
    HttpServerRequest request;
    @Inject
    CustomerCreateService customerCreateService;

    @POST
    @Path("/customerCreate")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "CustomerCreate")
    public CustomerCreateResponse customerCreate(ModCustomerCreate mod) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "CustomerCreate";
        CustomerCreateResponse customerCreateResponse= new CustomerCreateResponse();

        if(mod == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            customerCreateResponse.setResponseCode(400);
            customerCreateResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                customerCreateResponse = customerCreateService.customerCreateResponseService(mod,request);

                String response = customerCreateResponse.getFaultString();
                Log.writeLog(
                        request,
                        customerCreateResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "CustomerCreate",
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
        return customerCreateResponse;
    }

}
