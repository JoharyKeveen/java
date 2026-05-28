package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ContractServiceReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cil_5.contractservicesread.ContractServicesReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsContractServicesRead {
    @Context
    HttpServerRequest request;
    @Inject
    ContractServiceReadService serviceContractServiceRead;

    @GET
    @Path("/contractServicesRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ContractServicesRead")
    public ContractServicesReadResponse contractServicesRead(@QueryParam("coId") Long coId,@QueryParam("msisdn") String msisdn, @QueryParam("sncode") Long sncode,@QueryParam("profileId") Long profileId) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "ContractServicesRead";
        ContractServicesReadResponse contractServicesReadResponse= new ContractServicesReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && coId == null && sncode == null && profileId == null ){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractServicesReadResponse.setResponseCode(400);
            contractServicesReadResponse.setFaultString("Invalid Parameter");
        }
        else{
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                contractServicesReadResponse = serviceContractServiceRead.contractServicesReadservice(coId, msisdn, sncode, profileId,  request);
                String response = contractServicesReadResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ContractServicesRead",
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
        return contractServicesReadResponse;
    }
}
