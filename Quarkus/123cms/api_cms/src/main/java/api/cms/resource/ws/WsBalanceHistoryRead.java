package api.cms.resource.ws;

import api.cms.helper.DateParameter;
import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.BalanceHistoryReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cmi_5.balancehistoryread.BalanceHistoryReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Date;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsBalanceHistoryRead {
    @Context
    HttpServerRequest request;
    @Inject
    BalanceHistoryReadService balanceHistoryReadService;

    @GET
    @Path("/balanceHistoryRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="BalanceHistoryRead")
    public BalanceHistoryReadResponse balanceHistoryRead( @QueryParam("msisdn") String msisdn,@QueryParam("csId") Long csId, @QueryParam("coId") Long coId, @QueryParam("sncode") Long sncode, @QueryParam("sncodePub") String sncodePub, @QueryParam("snapFromDate")  String snapFromDate, @QueryParam("snapEndDate")  String snapEndDate) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="BalanceHistoryRead";
        BalanceHistoryReadResponse balanceHistoryReadResponse=new BalanceHistoryReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && csId==null && coId==null && snapFromDate==null && snapEndDate==null && sncode==null && sncodePub==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            balanceHistoryReadResponse.setResponseCode(400);
            balanceHistoryReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                Date datesnapFromDate = DateParameter.parse(snapFromDate);
                Date datesnapEndDate = DateParameter.parse(snapEndDate);
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                balanceHistoryReadResponse = balanceHistoryReadService.balanceHistoryRead(msisdn, csId, coId, sncode, sncodePub, datesnapFromDate, datesnapEndDate, request);

                String response = balanceHistoryReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "BalanceHistoryRead",
                        request.host(),
                        request.headers().get("ORIGIN")

                );
            }
            catch (InterruptedException | ExecutionException e){
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error, action);
            }
        }
        return balanceHistoryReadResponse;
    }
}
