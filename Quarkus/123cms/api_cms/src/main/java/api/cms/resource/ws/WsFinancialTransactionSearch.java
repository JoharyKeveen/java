package api.cms.resource.ws;

import api.cms.helper.*;
import api.cms.models.ApiError;
import api.cms.service.FinancialTransactionSearchService;
import com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch.FinancialTransactionSearchResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Date;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsFinancialTransactionSearch {
    @Context
    HttpServerRequest request;

    @Inject
    FinancialTransactionSearchService financialTransactionSearchService;
    @GET
    @Path("/financialTransactionSearch/{transactionRefnum}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "FinancialDocumentSearch")
    public FinancialTransactionSearchResponse financialTransactionSearch(@PathParam("transactionRefnum") String transactionRefnum, @QueryParam("entryDateFrom") String entryDateFrom, @QueryParam("entryDateUntil") String entryDateUntil) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="FinancialDocumentSearch";
        FinancialTransactionSearchResponse financialTransactionSearchResponse = new FinancialTransactionSearchResponse();

        if(transactionRefnum == null && entryDateFrom == null && entryDateUntil==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            financialTransactionSearchResponse.setResponseCode(400);
            financialTransactionSearchResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                Date dateEntryDateFrom = DateParameter.parse(entryDateFrom);
                Date dateEntryDateUntil = DateParameter.parse(entryDateUntil);
                financialTransactionSearchResponse = financialTransactionSearchService.financialTransactionSearch(transactionRefnum,dateEntryDateFrom,dateEntryDateUntil,request);
                String response = financialTransactionSearchResponse.getFaultString();
                Log.writeLog(
                        request,
                        financialTransactionSearchResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "financialTransactionSearch",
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
        return financialTransactionSearchResponse ;
    }
}
