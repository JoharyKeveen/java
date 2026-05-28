package api.cms.resource.ws;

import api.cms.helper.DateParameter;
import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import api.cms.models.ApiError;
import api.cms.service.CustomerPromotionsReadService;
import io.vertx.core.http.HttpServerRequest;
import com.client.lib.ericsson.ws_cmi_5.customerpromotionsread.CustomerPromotionsReadResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutionException;


@Path("/cms")
public class WsCustomerPromotionsRead {
    @Context
    HttpServerRequest request;
    @Inject
    CustomerPromotionsReadService customerPromotionsReadService;

    @GET
    @Path("/customerPromotionsRead")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Tag(name="CustomerPromotionsRead")
    public CustomerPromotionsReadResponse customerPromotionsRead(@QueryParam("msisdn") String msisdn, @QueryParam("csId") Long csId , @QueryParam("dateTo")  String dateTo , @QueryParam("ppPurpose") Long ppPurpose) throws Exception {
        long start                     = System.currentTimeMillis();
        StringJoiner builder           = new StringJoiner(";");
        ApiError error = new ApiError();
        String action = "CustomerPromotionsRead";
        CustomerPromotionsReadResponse customerPromotionsReadResponse = new CustomerPromotionsReadResponse();

        if(MsisdnHelper.msisdn32To261(msisdn) ==null && csId == null && dateTo==null && ppPurpose == null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            customerPromotionsReadResponse.setResponseCode(400);
            customerPromotionsReadResponse.setFaultString("Invalid Parameter");
        }
        else {
            try {
                msisdn = MsisdnHelper.msisdn32To261(msisdn);
                Date dateDateTo                = DateParameter.parse(dateTo);
                customerPromotionsReadResponse = customerPromotionsReadService.customerPromotionsRead(msisdn, csId, dateDateTo, ppPurpose,  request);

                String response = customerPromotionsReadResponse.getFaultString();
                Log.writeLog(

                        request,
                        customerPromotionsReadResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "CustomerPromotionsRead",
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
        return customerPromotionsReadResponse;
    }

}