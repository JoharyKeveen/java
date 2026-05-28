package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.CustomerWriteService;
import com.client.lib.cms.models.ModCustomerWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsCustomerWrite {

    @Context
    HttpServerRequest request;
    @Inject
    CustomerWriteService customerWriteService;

    @PUT
    @Path("customerWrite")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "CustomerWrite")
    public WsReponse customerWrite(ModCustomerWrite modCustomerWrite) throws Exception{
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "customerWrite";
        WsReponse response =new WsReponse();

        if(modCustomerWrite==null){
            error.setCode(400);

            error.setMessage("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            response.setResponseCode(400);
            response.setFaultString("Invalid Parameter");
        }
        else {
            try {
                response = customerWriteService.setcustomerWrite(modCustomerWrite, request);
                String faultString = response.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        faultString,
                        request.response().getStatusCode(),
                        "customerWrite",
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
        return response;

    }
}
