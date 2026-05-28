package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractServiceResourcesWriteService;
import com.client.lib.cms.models.ModContractServiceResourcesWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractServiceResourcesWrite {
    @Context
    HttpServerRequest request;

    @Inject
    ContractServiceResourcesWriteService contractServiceResourcesWriteService;
    @POST
    @Path("/contractServiceResourcesWrite")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name = "contractServiceResourcesWrite")
    public WsReponse contractServiceParameterWriteService(ModContractServiceResourcesWrite mod) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="contractServiceResourcesWrite";
        WsReponse contractServiceResourcesWrite = new WsReponse();
        if(mod==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractServiceResourcesWrite.setResponseCode(400);
            contractServiceResourcesWrite.setFaultString("Invalid Parameter");
        }else {
            try {
                 contractServiceResourcesWrite= contractServiceResourcesWriteService.contractServiceResourcesWriteServ(mod,request);
                String response = contractServiceResourcesWrite.getFaultString();
                Log.writeLog(
                        request,
                        mod.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "contractServiceResourcesWrite",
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

        return contractServiceResourcesWrite;

    }
}
