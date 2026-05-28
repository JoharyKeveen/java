package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractWriteService;
import com.client.lib.cms.models.ModContractWrite;
import com.client.lib.ericsson.ws_cmi_5.contractwrite.ContractWriteResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractWrite {
    @Context
    HttpServerRequest request;

    @Inject
    ContractWriteService contractWriteService;

    @PUT
    @Path("/contractWrite")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractWrite")
    public ContractWriteResponse contractWrite(ModContractWrite modContractWrite) throws Exception{

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "contractWrite";
        ContractWriteResponse contractWriteResponse =new ContractWriteResponse();

        if(modContractWrite==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractWriteResponse.setResponseCode(400);
            contractWriteResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                contractWriteResponse = contractWriteService.contractWriteServices(modContractWrite, request);

                String response = contractWriteResponse.getFaultString();
                Log.writeLog(
                        request,
                        "msisdn",
                        start,
                        response,
                        request.response().getStatusCode(),
                        "contractWrite",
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
        return contractWriteResponse;
    }

}
