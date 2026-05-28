package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractServicesAddService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractservicesadd.ServicesRequest;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractServicesAdd {

    @Context
    HttpServerRequest request;
    @Inject
    ContractServicesAddService contractServicesAddService;

    @POST
    @Path("/contractServicesAdd")
    @Consumes({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ContractServicesAdd")
    public WsReponse contractServicesAdd(@QueryParam("msisdn") String msisdn,@QueryParam("coId") Long coId,ServicesRequest servicesRequest) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "ContractServicesAdd";
        WsReponse wsReponse = new WsReponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && coId == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            wsReponse.setResponseCode(400);
            wsReponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                wsReponse = contractServicesAddService.contractServicesAdd( msisdn,coId, servicesRequest,request);
                String response = wsReponse.getFaultString();
                Log.writeLog(
                        request,
                        "msisdn:"+msisdn+";coId:"+coId+";servicesRequest" +servicesRequest,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractServicesAdd",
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
        return wsReponse;
    }

}
