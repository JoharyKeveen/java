package api.cms.resource.ws;


import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractCreateService;
import com.client.lib.cms.models.ModContractCreate;
import com.client.lib.ericsson.ws_cil_5.contractcreate.ContractCreateResponse;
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
public class WsContractCreate {
    @Inject
    ContractCreateService contractCreateService;

    @Context
    HttpServerRequest request;

    @PUT
    @Path("/contractCreate")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractCreate")
    public ContractCreateResponse contractCreate(ModContractCreate mod) throws Exception{
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="ContractCreate";
        ContractCreateResponse contractCreateResponse = new ContractCreateResponse();
        if(mod == null ) {
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractCreateResponse.setResponseCode(400);
            contractCreateResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                contractCreateResponse = contractCreateService.contractCreateResponse(mod,request);
                String response = contractCreateResponse.getFaultString();
                Log.writeLog(

                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractCreate",
                        request.host(),
                        request.headers().get("ORIGIN")


                );
            }
            catch (ExecutionException e){
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error, action);
            }
        }
        return contractCreateResponse;
    }
}
