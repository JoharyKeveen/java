package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.ProductChangeService;
import com.client.lib.cms.models.ModProductChange;
import com.client.lib.ericsson.ws_cil_5.productchange.ProductChangeResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;

@Path("/cms")
public class WsProductChange {

    @Context
    HttpServerRequest request;
    @Inject
    ProductChangeService productChangeService;

    @POST
    @Path("/productChange")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="ProductChange")
    public ProductChangeResponse productChange (ModProductChange modProductChange) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action ="ProductChange";
        ProductChangeResponse productChangeResponse=new ProductChangeResponse();


        if(modProductChange == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            productChangeResponse.setResponseCode(400);
            productChangeResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {

                productChangeResponse = productChangeService.productChangeResponseService(modProductChange,request);
                String response = productChangeResponse.getFaultString();
                Log.writeLog(
                        request,
                        productChangeResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "ProductChange",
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
        return productChangeResponse;
    }

}
