package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractServicesWriteService;
import com.client.lib.cms.models.ModContractServicesWrite;
import com.client.lib.ericsson.ws_cil_5.contractserviceswrite.ContractServicesWriteResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractServicesWrite {

    @Context
    HttpServerRequest request;

    @Inject
    ContractServicesWriteService contractServicesWriteService;

    @POST
    @Path("/contractServicesWrite")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractServicesWrite")
    public ContractServicesWriteResponse contractServicesWrite(ModContractServicesWrite mod) throws Exception{

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "contractServicesWrite";
        ContractServicesWriteResponse contractServicesWriteResponse = new ContractServicesWriteResponse();


        if(mod==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractServicesWriteResponse.setResponseCode(400);
            contractServicesWriteResponse.setFaultString("Invalid Parameter");

        }
        else {
            try {
                 contractServicesWriteResponse = contractServicesWriteService.contractServicesWriteService(mod,request);

                String response = contractServicesWriteResponse.getFaultString();
                Log.writeLog(
                        request,
                        mod.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "contractServicesWrite",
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
        return contractServicesWriteResponse;
    }
}
