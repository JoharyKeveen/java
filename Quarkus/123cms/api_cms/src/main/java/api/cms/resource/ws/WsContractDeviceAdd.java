package api.cms.resource.ws;


import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ContractDeviceAddService;
import com.client.lib.ericsson.ws_cil_5.contractdeviceadd.ContractDeviceAddResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;

@Path("/cms")
public class WsContractDeviceAdd {

    @Inject
    ContractDeviceAddService contractDeviceAddService;

    @Context
    HttpServerRequest request;

    @PUT
    @Path("/contractDeviceAdd")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name = "ContractDeviceAdd")
    public ContractDeviceAddResponse contractDeviceAddResponseWs(@QueryParam("resType") Long resType, @QueryParam("resId")Long resId) throws Exception{


        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action="contractDeviceAdd";
        ContractDeviceAddResponse contractDeviceAddResponse = new ContractDeviceAddResponse();

        if(resType == null && resId == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            contractDeviceAddResponse.setResponseCode(400);
            contractDeviceAddResponse.setFaultString("Invalid Parameter");
        }
        else{
            try {
                 contractDeviceAddResponse = contractDeviceAddService.contractDeviceAddServices(resType,resId,request);

                String response = contractDeviceAddResponse.getFaultString();
                Log.writeLog(
                        request,
                        null,
                        start,
                        response,
                        request.response().getStatusCode(),
                        "contractDeviceAdd",
                        request.host(),
                        request.headers().get("ORIGIN")

                );

            }catch (Exception e){
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            }
        }

        return contractDeviceAddResponse;
    }
}
