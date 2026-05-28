package api.cms.resource.ws;


import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.UsageDataRecordsReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.addressread.AddressReadResponse;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;
import com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread.UsageDataRecordsReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Date;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;


@Path("/cms")
public class WsUsageDataRecordsRead {
    @Context
    HttpServerRequest request;
    @Inject
    UsageDataRecordsReadService usageDataRecordsReadService;

    @GET
    @Path("/usageDataRecordsRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="UsageDataRecordsRead")
    public UsageDataRecordsReadResponse UsageDataRecordsRead(@QueryParam("msisdn") String msisdn,@QueryParam("coId") Long coId, @QueryParam("csId") Long csId , @QueryParam("searchLimit") Long searchLimit, @QueryParam("startFromDate") Date startFromDate, @QueryParam("startToDate") Date startToDate) throws Exception {

        long start                                                = System.currentTimeMillis();
        msisdn                                                    = MsisdnHelper.msisdn32To261(msisdn);

        ApiError error                                            = new ApiError();
        String action                                             = "UsageDataRecordsRead";
        UsageDataRecordsReadResponse usageDataRecordsReadResponse = new UsageDataRecordsReadResponse();

        if(msisdn == null && coId ==null && csId == null && searchLimit ==null && startFromDate ==null && startToDate == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            usageDataRecordsReadResponse.setResponseCode(400);
            usageDataRecordsReadResponse.setFaultString("Invalid Parameter");
        }else {
            try {
                usageDataRecordsReadResponse = usageDataRecordsReadService.usageDataRecordsReadService(msisdn, coId, csId, searchLimit, startFromDate, startToDate, request);
                String response              = usageDataRecordsReadResponse.getFaultString();

                Log.writeLog(
                        request,
                        usageDataRecordsReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "usageDataRecordsRead",
                        request.host(),
                        request.headers().get("ORIGIN")

                );
            } catch (Exception e) {
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            }
        }

        return usageDataRecordsReadResponse;
    }

}


