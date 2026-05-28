package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractsSearchService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;


@Path("/cms")
public class WsContractsSearch {
    @Inject
    ContractsSearchService contractsSearchService;

    @Context
    HttpServerRequest request;

    @GET
    @Path("/contractsSearchCurrent")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ContractsSearchCurrent")
    public ContractsListpartResponse contractsSearchCurrent(@QueryParam("csIdPub") String csIdPub,
                                                                      @QueryParam("msisdn") String msisdn,
                                                                      @QueryParam("stmedno") String stmedno,
                                                                      @QueryParam("csId") Long csId,
                                                                      @QueryParam("coStatus") Long coStatus,
                                                                      @QueryParam("srchCount") Long srchCount,
                                                                      @QueryParam("dirnum") String dirnum,
                                                                      @QueryParam("searcher") String searcher,
                                                                      @QueryParam("adrEmail") String adrEmail
                                                                      ) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "ContractsSearchCurrent";
        ContractsListpartResponse contractsListpartResponse = new ContractsListpartResponse();

        if(csIdPub == null && MsisdnHelper.msisdn32To261(msisdn)==null && stmedno==null && csId==null&& coStatus==null&& srchCount==null&& dirnum==null&& searcher==null&& adrEmail==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);

            contractsListpartResponse.setResponseCode(400);
            contractsListpartResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                contractsListpartResponse = contractsSearchService.contractsSearchCurrent(csIdPub, MsisdnHelper.msisdn32To261(msisdn), stmedno, csId, coStatus, srchCount, dirnum, searcher, adrEmail,request);
                String response = contractsListpartResponse.getFaultString();

                Log.writeLog(
                        request,
                        contractsListpartResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractsSearchCurrent",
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
        }
        return contractsListpartResponse;

    }
    @GET
    @Path("/contractsSearch")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ContractsSearch")
    public  ContractsSearchResponse contractsSearch(@QueryParam("csIdPub") String csIdPub,
                                                              @QueryParam("msisdn") String msisdn,
                                                              @QueryParam("stmedno") String stmedno,
                                                              @QueryParam("csId") Long csId,
                                                              @QueryParam("coStatus") Long coStatus,
                                                              @QueryParam("srchCount") Long srchCount,
                                                              @QueryParam("dirnum") String dirnum,
                                                              @QueryParam("searcher") String searcher,
                                                              @QueryParam("adrEmail") String adrEmail) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "ContractsSearch";
        ContractsSearchResponse contractsSearchResponse = new ContractsSearchResponse();

        if(csIdPub == null && MsisdnHelper.msisdn32To261(msisdn)==null && stmedno==null && csId==null&& coStatus==null&& srchCount==null&& dirnum==null&& searcher==null&& adrEmail==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractsSearchResponse.setResponseCode(400);
            contractsSearchResponse.setFaultString("Bad Request");
        }
        else {
            try {
                contractsSearchResponse = contractsSearchService.contractsSearch(csIdPub, msisdn, stmedno, csId, coStatus, srchCount, dirnum, searcher, adrEmail, request);
                String response = contractsSearchResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractsSearch",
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
        }
        return contractsSearchResponse;

    }

}
