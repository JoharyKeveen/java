package api.cms.resource.ws;
//Ressource ty e
import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.AddressWriteService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.cms.models.ModAddressWrite;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Locale;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsAddressWrite {

    @Context
    HttpServerRequest request;

    @Inject
    AddressWriteService addressWriteService;

    @POST
    @Path("/addressWrite")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name = "AddressWrite")
    public AddressWriteResponse addressWrite(ModAddressWrite modAddressWrite) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="AddressWrite";
        AddressWriteResponse addressWriteResponse = new AddressWriteResponse();


        if(modAddressWrite==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            addressWriteResponse.setResponseCode(400);
            addressWriteResponse.setFaultString("Invalid Parameter");
        }
        try{
            addressWriteResponse = addressWriteService.addressWriteService(modAddressWrite,request);
            String response= addressWriteResponse.getFaultString();
            Log.writeLog(
                    request,
                    modAddressWrite.toString(),
                    start,
                    response,
                    request.response().getStatusCode(),
                    "AddressWrite",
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

        return addressWriteResponse;
        }

}
