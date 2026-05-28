package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractDevicesReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cmi_5.contractdevicesread.ContractDevicesReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractDevicesRead {
    @Context
    HttpServerRequest request;
    @Inject
    ContractDevicesReadService contractDevicesReadService;

    @GET
    @Path("/contractDevicesRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractDevicesRead")
    public ContractDevicesReadResponse contractDevicesRead(@QueryParam("coId") Long coId, @QueryParam("msisdn") String msisdn) throws Exception {

        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="contractDevicesRead";
        ContractDevicesReadResponse contractDevicesReadResponse = new ContractDevicesReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn)==null && coId==null) {
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractDevicesReadResponse.setResponseCode(400);
            contractDevicesReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                contractDevicesReadResponse = contractDevicesReadService.contractDevicesReadService(coId, msisdn, request);

                String response = contractDevicesReadResponse.getFaultString();
                Log.writeLog(

                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractDevicesRead",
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
        return contractDevicesReadResponse;

    }
}
