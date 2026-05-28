package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractWriteService;
import api.cms.service.DirectoryNumberStatusWriteService;
import com.client.lib.cms.models.ModContractWrite;
import com.client.lib.ericsson.ws_cmi_5.contractwrite.ContractWriteResponse;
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
public class WsDirectoryNumberStatusWrite {

    @Context
    HttpServerRequest request;

    @Inject
    DirectoryNumberStatusWriteService directoryNumberStatusWriteService;

    @PUT
    @Path("/directorynumberstatuswrite")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "DirectoryNumberStatusWrite")
    public WsReponse directoryNumberStatusWrite(@QueryParam("plcode") Long plcode, @QueryParam("plnetId") Long plnetId, @QueryParam("dnNum") String dnNum, @QueryParam("status") String status) throws Exception{

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "DirectoryNumberStatusWrite";
        WsReponse wsReponse =new WsReponse();

        if(plcode==null && plnetId ==null && dnNum == null && status == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            wsReponse.setResponseCode(400);
            wsReponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                wsReponse = directoryNumberStatusWriteService.setDirectoryNumberStatusWriteServices(plcode,plnetId,dnNum,status,request);

                String response = wsReponse.getFaultString();
                Log.writeLog(
                        request,
                        "msisdn",
                        start,
                        response,
                        request.response().getStatusCode(),
                        "DirectoryNumberStatusWrite",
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
