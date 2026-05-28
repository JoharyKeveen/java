package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractServiceParameterWriteService;
import com.client.lib.cms.models.ModContractServiceParametersWrite;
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
public class WsContractServiceParameterWrite {

    @Context
    HttpServerRequest request;

    @Inject
    ContractServiceParameterWriteService contractServiceParametersWriteService;

    @POST
    @Path("/contractServiceParametersWrite")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractServiceParametersWrite")
    public WsReponse contractServiceParametersWrite(ModContractServiceParametersWrite mod) throws Exception {
            long start                     = System.currentTimeMillis();
            StringJoiner builder           = new StringJoiner(";");
            ApiError error = new ApiError();
            String action="contractServiceParametersWrite";
            WsReponse contractServiceParametersWrite = new WsReponse();
            if(mod==null){
                error.setCode(400);
                error.setMessage("Bad Request");
                error.setReason("Invalid Parameter");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
                contractServiceParametersWrite.setResponseCode(400);
                contractServiceParametersWrite.setFaultString("Invalid Parameter");
            }else {
                try {
                    contractServiceParametersWrite = contractServiceParametersWriteService.ContractServiceParameterWrite(mod, request);
                    String response = contractServiceParametersWrite.getFaultString();
                    Log.writeLog(
                            request,
                            mod.toString(),
                            start,
                            response,
                            request.response().getStatusCode(),
                            "contractServiceParametersWrite",
                            request.host(),
                            request.headers().get("ORIGIN")
                    );
                } catch (InterruptedException | ExecutionException e) {
                    error.setCode(500);
                    error.setMessage("Internal Serveur Error");
                    error.setReason("Ressource Indisponnible");
                    ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error, action);
                }
            }

            return contractServiceParametersWrite;

    }
}
