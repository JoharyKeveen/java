package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.FinancialDocumentDetailReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread.FinancialDocumentDetailReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsFinancialDocumentDetailRead {
    @Context
    HttpServerRequest request;

    @Inject
    FinancialDocumentDetailReadService financialDocumentDetailReadService;

    @GET
    @Path("/financialDocumentDetailRead/{documentId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "FinancialDocumentDetailRead")
    public FinancialDocumentDetailReadResponse financialDocumentDetailRead (@PathParam("documentId") Long documentId) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="FinancialDocumentDetailRead";
        FinancialDocumentDetailReadResponse financialDocumentDetailReadResponse = new FinancialDocumentDetailReadResponse();

        if(documentId==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            financialDocumentDetailReadResponse.setResponseCode(400);
            financialDocumentDetailReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                financialDocumentDetailReadResponse = financialDocumentDetailReadService.financialDocumentDetailRead(documentId, request);
                String response = financialDocumentDetailReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        financialDocumentDetailReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "FinancialDocumentDetailRead",
                        request.host(),
                        request.headers().get("ORIGIN")
                );
            }
            catch (InterruptedException| ExecutionException e){
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error, action);
            }
        }
        return financialDocumentDetailReadResponse;

    }
}
