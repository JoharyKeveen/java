package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.StoragemediumSearchService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;
import com.client.lib.ericsson.ws_cmi_5.storagemediumsearch.StorageMediumSearchResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsStorageMediumSearch {
    @Context
    HttpServerRequest request;
    @Inject
    StoragemediumSearchService storagemediumSearchService;

    @GET
    @Path("/storageMediumSearch")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "StorageMediumSearch")
    public StorageMediumSearchResponse storageMediumSearch(@QueryParam("msisdn") String msisdn, @QueryParam("stmedno") String stmedno) throws Exception {
        long start                                              = System.currentTimeMillis();
        ApiError error = new ApiError();
        String action ="StorageMediumSearch";
        StorageMediumSearchResponse storageMediumSearchResponse = new StorageMediumSearchResponse();

        if(msisdn ==null && stmedno == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            storageMediumSearchResponse.setResponseCode(400);
            storageMediumSearchResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                storageMediumSearchResponse = storagemediumSearchService.storageMediumSearch(msisdn, stmedno, request);
                String response = storageMediumSearchResponse.getFaultString();
                Log.writeLog(
                        request,
                        storageMediumSearchResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "StorageMediumSearch",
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
        return storageMediumSearchResponse;

    }

}
