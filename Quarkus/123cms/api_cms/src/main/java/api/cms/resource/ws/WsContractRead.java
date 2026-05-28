package api.cms.resource.ws;

import api.cms.config.LogWrite;
import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractinforead.ContractInfoReadResponse;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;
import com.client.lib.ericsson.ws_cmi_5.contractprepaiddataread.ContractPrepaidDataReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;


@Path("/cms")
public class WsContractRead {
    @Context
    HttpServerRequest request;
    @Inject
    ContractReadService contractReadService;

    @GET
    @Path("/contractRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ContractRead")
    public ContractReadResponse contractRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn) throws Exception {
        long start                                = System.currentTimeMillis();
        StringJoiner builder                      = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="ContractRead";
        ContractReadResponse contractReadResponse = new ContractReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && coId == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractReadResponse.setResponseCode(400);
            contractReadResponse.setFaultString("Invalid Parameter");

        }else {
            try {
                msisdn                                    = MsisdnHelper.msisdn32To261(msisdn);
                contractReadResponse = contractReadService.contractReadService(coId, msisdn, request);
                String response = contractReadResponse.getFaultString();

                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractRead",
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
        return contractReadResponse;
    }
}
