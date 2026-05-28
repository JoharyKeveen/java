package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.AddressWriteClient;
import com.client.ScheduledJobCreateClient;
import com.client.lib.cms.models.ModAddressWrite;
import com.client.lib.cms.models.ModScheduleJobCreate;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;
import com.client.lib.ericsson.ws_cil_5.scheduledjobcreate.ScheduledJobCreateResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ScheduledJobCreateService {
    ScheduledJobCreateClient cmsClient;
    @Inject
    CmsApplicationProperties cmsApplicationProperties;

    void init() {
        try {
            cmsClientInit();
        }
        catch (SOAPException exception){
            System.out.println("CMS ERROR CAUSE: " + exception.getCause() + " WITH MESSAGE: " + exception.getMessage());
        }
    }

    void cmsClientInit() throws SOAPException {
        cmsClient = new ScheduledJobCreateClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }
    public ScheduledJobCreateResponse scheduledJobCreateService (ModScheduleJobCreate modScheduleJobCreate, HttpServerRequest request) throws Exception {

        init();
        ScheduledJobCreateResponse scheduledJobCreateResponse=cmsClient.setScheduledJobCreate(modScheduleJobCreate,request);
        return scheduledJobCreateResponse;

    }

}
