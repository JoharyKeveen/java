package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.FinancialTransactionWriteService;
import com.client.lib.cms.models.ModFinancialTransactionWrite;
import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.FinancialTransactionWriteResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsFinancialTransactionWrite {

    @Context
    HttpServerRequest request;
    @Inject
    FinancialTransactionWriteService financialTransactionWriteService;

    @PUT
    @Path("/financialTransactionWrite")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name = "FinancialTransactionWrite")
    public FinancialTransactionWriteResponse financialTransactionWrite(ModFinancialTransactionWrite modFinancialTransactionWrite) throws Exception{
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="financialTransactionWrite";
        FinancialTransactionWriteResponse financialTransactionWriteResponse = new FinancialTransactionWriteResponse();


        if(modFinancialTransactionWrite==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            financialTransactionWriteResponse.setResponseCode(400);
            financialTransactionWriteResponse.setFaultString("Invalid Parameter");
        }
        try{
            financialTransactionWriteResponse = financialTransactionWriteService.financialTransactionWr(modFinancialTransactionWrite,request);
            String response= financialTransactionWriteResponse.getFaultString();
            Log.writeLog(
                    request,
                    financialTransactionWriteResponse.toString(),
                    start,
                    response,
                    request.response().getStatusCode(),
                    "financialTransactionWrite",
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

        return financialTransactionWriteResponse;

    }

}
