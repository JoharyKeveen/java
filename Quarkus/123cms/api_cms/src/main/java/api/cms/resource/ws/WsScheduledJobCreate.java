package api.cms.resource.ws;

import api.cms.helper.ExceptionHandlerResponse;
import api.cms.helper.Log;
import api.cms.models.ApiError;
import api.cms.service.ScheduledJobCreateService;
import com.client.lib.cms.models.ModScheduleJobCreate;
import com.client.lib.ericsson.ws_cil_5.scheduledjobcreate.ScheduledJobCreateResponse;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;


@Path("/cms")
public class WsScheduledJobCreate {
    HttpServerRequest request;

    @Inject
    ScheduledJobCreateService scheduledJobCreateService;

    @POST
    @Path("/scheduledJobCreate")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Tag(name="ScheduledJobCreate")
    public ScheduledJobCreateResponse scheduledJobCreate(ModScheduleJobCreate modScheduleJobCreate){

        long start = System.currentTimeMillis();
        ApiError error = new ApiError();
        String action="ScheduledJobCreate";
        ScheduledJobCreateResponse scheduledJobCreateResponse = new ScheduledJobCreateResponse();

        if (modScheduleJobCreate==null){
            error.setCode(400);
            error.setMessage("Bad Request");
            error.setReason("Invalid Parameter");
            ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            scheduledJobCreateResponse.setResponseCode(400);
            scheduledJobCreateResponse.setFaultString("Invalid Parameter");
        }

        else{

            try{
                scheduledJobCreateResponse = scheduledJobCreateService.scheduledJobCreateService(modScheduleJobCreate,request);
                String response= scheduledJobCreateResponse.getFaultString();
                Log.writeLog(
                        request,
                        scheduledJobCreateResponse.toString(),
                        start,
                        response,
                        request.response().getStatusCode(),
                        "AddressWrite",
                        request.host(),
                        request.headers().get("ORIGIN")
                );
            }
           catch (Exception e) {
                error.setCode(500);
                error.setMessage("Internal Serveur Error");
                error.setReason("Ressource Indisponnible");
                ExceptionHandlerResponse.handleExceptionApiResponse(request, start, error,action);
            }
        }
        return scheduledJobCreateResponse;

    }

}
