package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractRessourcesReplaceService;
import api.cms.service.ContractWriteService;
import com.client.lib.cms.models.ModContractResourcesReplace;
import com.client.lib.cms.models.ModContractWrite;
import com.client.lib.ericsson.ws_cil_5.contractresourcesreplace.ContractResourcesReplaceResponse;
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
public class WsContractRessourcesReplace {
    @Context
    HttpServerRequest request;

    @Inject
    ContractRessourcesReplaceService contractRessourcesReplaceService;

    @PUT
    @Path("/contractResourcesReplace")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractResourcesReplace")
    public ContractResourcesReplaceResponse contractResourcesReplace(ModContractResourcesReplace mod) throws Exception{

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "ContractResourcesReplace";
        ContractResourcesReplaceResponse contractResourcesReplaceResponse =new ContractResourcesReplaceResponse();

        if(mod==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractResourcesReplaceResponse.setResponseCode(400);
            contractResourcesReplaceResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                contractResourcesReplaceResponse = contractRessourcesReplaceService.contractResourcesReplaceService(mod, request);

                String response = contractResourcesReplaceResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "contractResourcesReplace",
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
        return null;
    }

}
