package api.cms.resource.ws;


import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.CustomerSearchService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractbundleread.ContractBundleReadResponse;
import com.client.lib.ericsson.ws_cil_5.customerssearch.CustomersSearchResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsCustomerSearch {
    @Context
    HttpServerRequest request;
    @Inject
    CustomerSearchService customerSearchService;

    @GET
    @Path("/customersSearch")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="CustomersSearch")
    public CustomersSearchResponse customerSearch(@QueryParam("adrIdno") String adrIdno, @QueryParam("csCode") String csCode, @QueryParam("csIdPub")String csIdPub, @QueryParam("msisdn") String msisdn,
                                                            @QueryParam("adrLname") String adrLname, @QueryParam("adrFname") String adrFname,
                                                            @QueryParam("flagCase") Boolean flagCase, @QueryParam("partyType") String partyType,
                                                            @QueryParam("csStatus") String csStatus, @QueryParam("srchCount") Long srchCount
                                                            ) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "CustomerRead";
        CustomersSearchResponse customersSearchResponse = new CustomersSearchResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && adrIdno == null && csCode == null && csIdPub == null && adrLname == null && adrFname == null && flagCase == null && partyType == null && csStatus == null && srchCount == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            customersSearchResponse.setResponseCode(400);
            customersSearchResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                customersSearchResponse = customerSearchService.customerSearch(MsisdnHelper.msisdn32To261(msisdn), adrIdno, csCode,csIdPub, adrLname, adrFname, flagCase, partyType, csStatus, srchCount, request);
                String response = customersSearchResponse.getFaultString();

                Log.writeLog(

                        request,
                        customersSearchResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "CustomersSearch",
                        request.host(),
                        request.headers().get("ORIGIN")

                );
            }
            catch (InterruptedException | ExecutionException e){
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
                customersSearchResponse.setResponseCode(500);
                customersSearchResponse.setFaultString("Ressource Indisponnible");
            }
        }

        return customersSearchResponse;
    }
}
