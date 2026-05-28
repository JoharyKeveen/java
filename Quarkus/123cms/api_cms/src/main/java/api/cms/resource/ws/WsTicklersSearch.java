package api.cms.resource.ws;

import api.cms.helper.DateParameter;
import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.TicklersSearchService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;
import com.client.lib.ericsson.ws_cmi_5.ticklerssearch.TicklersSearchResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Date;
import java.util.StringJoiner;

@Path("/cms")
public class WsTicklersSearch {
    @Context
    HttpServerRequest request;
    @Inject
    TicklersSearchService ticklersSearchService;

    @GET
    @Path("/ticklersSearch")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "TicklersSearch")
    public TicklersSearchResponse ticklersSearch( @QueryParam("csId") Long csId, @QueryParam("coId") String coId,@QueryParam("msisdn") String msisdn, @QueryParam("fromCreationDate") String fromCreationDate, @QueryParam("toCreationDate") String toCreationDate) throws Exception {
        long start                                          = System.currentTimeMillis();
        ApiError error = new ApiError();
        String action ="ticklersSearch";
        TicklersSearchResponse ticklersSearchResponse       = new TicklersSearchResponse();

        if(csId ==null && coId ==null && MsisdnHelper.msisdn32To261(msisdn)==null && fromCreationDate == null && toCreationDate ==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            ticklersSearchResponse.setResponseCode(400);
            ticklersSearchResponse.setFaultString("Invalid Parameter");
        }else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                Date dateFromCreationDate = DateParameter.parse(fromCreationDate);
                Date dateToCreationDate = DateParameter.parse(toCreationDate);
                ticklersSearchResponse = ticklersSearchService.ticklersSearchService(csId, coId, msisdn, dateFromCreationDate, dateToCreationDate, request);
                String response = ticklersSearchResponse.getFaultString();

                Log.writeLog(
                        request,
                        ticklersSearchResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "TicklersSearch",
                        request.host(),
                        request.headers().get("ORIGIN")

                );
            } catch (Exception e) {
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error, action);
            }
        }
            return ticklersSearchResponse;

    }
}


