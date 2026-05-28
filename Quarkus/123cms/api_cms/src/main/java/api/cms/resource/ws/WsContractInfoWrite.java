package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractInfoWriteService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.cms.models.ModContractInfoWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractInfoWrite {
        @Context
        HttpServerRequest request;

        @Inject
        ContractInfoWriteService contractInfoWriteService;


        @POST
        @Path("/contractInfoWrite")
        @Produces(MediaType.APPLICATION_JSON)
        @Consumes(MediaType.APPLICATION_JSON)
        @Tag(name = "ContractInfoWrite")
        public WsReponse contractInfoWrite(ModContractInfoWrite modContractInfoWrite) throws Exception {
                long start                     = System.currentTimeMillis();
                StringJoiner builder           = new StringJoiner(";");
                ApiError error = new ApiError();
                String action="contractInfoWrite";
                WsReponse wsReponse = new WsReponse();

                if(modContractInfoWrite==null){
                        error.setCode(400);
                        error.setMessage("Bad Request");
                        error.setReason("Invalid Parameter");
                        ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
                        wsReponse.setResponseCode(400);
                        wsReponse.setFaultString("Invalid Parameter");
                }
                else {
                        try {
                                wsReponse = contractInfoWriteService.contractInfoWriteService(modContractInfoWrite,request);

                                String response = wsReponse.getFaultString();
                                Log.writeLog(
                                        request,
                                        modContractInfoWrite.toString(),
                                        start,
                                        response,
                                        request.response().getStatusCode(),
                                        "contractInfoWrite",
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
                return wsReponse;
        }
}
