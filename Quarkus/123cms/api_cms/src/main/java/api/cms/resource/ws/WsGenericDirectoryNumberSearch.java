package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.GenericDirectoryNumberSearchService;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.DntypesRequest;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.StatusesRequest;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_4.financialdocumentsearch.FinancialDocumentSearchResponse;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.GenericDirectoryNumberSearchResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.math.BigInteger;
import java.util.Collections;
import java.util.List;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsGenericDirectoryNumberSearch {
    @Context
    HttpServerRequest request;
    @Inject
    GenericDirectoryNumberSearchService genericDirectoryNumberSearchService;

    @POST
    @Path("/genericDirectoryNumberSearch")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name = "GenericDirectoryNumberSearch")
    public GenericDirectoryNumberSearchResponse genericDirectoryNumberSearch (@QueryParam("dirnum") String dirnum, InputAttributes inputAttributes, @QueryParam("searchCount") BigInteger searchCount) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="GenericDirectoryNumberSearch";
        GenericDirectoryNumberSearchResponse genericDirectoryNumberSearchResponse = new GenericDirectoryNumberSearchResponse();
        DntypesRequest dntypes = new DntypesRequest();
        StatusesRequest dnstatus = new StatusesRequest();
        if (inputAttributes.getDntypes()!=null)
            dntypes = inputAttributes.getDntypes();

        if(inputAttributes.getStatuses()!=null)
            dnstatus = inputAttributes.getStatuses();

        if(dirnum==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            genericDirectoryNumberSearchResponse.setResponseCode(400);
            genericDirectoryNumberSearchResponse.setFaultString("Invalid Parameter");
        }
        else {
            if(dntypes.getDnCode().get(0) == 0) { //1: platine; 2: gold; 3: standard; 41: argent; 43: reservé business
                dntypes.setDnCode(Collections.singletonList(3L));
            }
            try {
                genericDirectoryNumberSearchResponse = genericDirectoryNumberSearchService.genericDirectoryNumberSearch(dirnum,dnstatus, 1001L, 1L, 1L, null, 1L,dntypes, searchCount, request);
                String response = genericDirectoryNumberSearchResponse.getFaultString();
                Log.writeLog(
                        request,
                        genericDirectoryNumberSearchResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "GenericDirectoryNumberSearch",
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
        return genericDirectoryNumberSearchResponse;
    }

}
