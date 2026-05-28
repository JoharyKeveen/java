package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.FinancialDocumentSearchService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_4.financialdocumentsearch.FinancialDocumentSearchResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsFinancialDocumentSearch {
    @Context
    HttpServerRequest request;

    @Inject
    FinancialDocumentSearchService financialDocumentSearchService;

    @GET
    @Path("/financialDocumentSearch")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "FinancialDocumentSearch")
    public FinancialDocumentSearchResponse financialDocumentSearch(@QueryParam("msisdn") String msisdn,@QueryParam("csId") Long csId, @QueryParam("resultLimit") Integer resultLimit, @QueryParam("ref") String ref, @QueryParam("documentStatus") String documentStatus) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="FinancialDocumentSearch";
        FinancialDocumentSearchResponse financialDocumentSearchResponse = new FinancialDocumentSearchResponse();
        System.out.println("");
        if(MsisdnHelper.msisdn32To261(msisdn)==null && csId==null && resultLimit==null && ref==null ){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            financialDocumentSearchResponse.setResponseCode(400);
            financialDocumentSearchResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                financialDocumentSearchResponse = financialDocumentSearchService.financialDocumentSearchService(msisdn, csId, resultLimit, ref, documentStatus,request);
                String response = financialDocumentSearchResponse.getFaultString();
                Log.writeLog(
                        request,
                        financialDocumentSearchResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "financialDocumentSearch",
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
        return financialDocumentSearchResponse ;
    }

}
