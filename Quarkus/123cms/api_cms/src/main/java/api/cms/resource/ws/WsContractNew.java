package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractNewService;
import com.client.lib.ericsson.ws_cil_5.contractnew.ContractNewResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractNew {
    @Context
    HttpServerRequest request;

    @Inject
    ContractNewService contractNewService;


    @POST
    @Path("/contractNew")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractNew")
    public ContractNewResponse wsContractNewResponse(@QueryParam("msisdn") String msisdn,@QueryParam("csId") Long csId, @QueryParam("contractTypeId") Long contractTypeId, @QueryParam("sccode") Long sccode,
                                                     @QueryParam("submId") Long submId,@QueryParam("plcode") Long plcode, @QueryParam("chargingPeriodAdjustmentReference") String chargingPeriodAdjustmentReference,
                                                     @QueryParam("rpcode") Long rpcode, @QueryParam("sdpid") Long sdpid) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="ContractNew";

        ContractNewResponse contractNewResponse =new ContractNewResponse();
        if(msisdn ==null && csId ==null && contractTypeId ==null && sccode ==null && submId ==null && plcode ==null && chargingPeriodAdjustmentReference ==null && rpcode ==null && sdpid ==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractNewResponse.setResponseCode(400);
            contractNewResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                contractNewResponse = contractNewService.contractNewService(msisdn,csId,1L,1L,1L,1001L,"B",rpcode,1L,request);

                String response = contractNewResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractNew",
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
        return contractNewResponse;
    }
}
