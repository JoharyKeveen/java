package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CustomerReadClient;
import com.client.UsageDataRecordsClient;
import com.client.lib.ericsson.ws_cil_5.customerread.CustomerReadResponse;
import com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread.UsageDataRecordsReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.QueryParam;
import javax.xml.soap.SOAPException;
import java.util.Date;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class UsageDataRecordsReadService {
    UsageDataRecordsClient cmsClient;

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
        cmsClient = new UsageDataRecordsClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public UsageDataRecordsReadResponse usageDataRecordsReadService (String msisdn,Long coId, Long csId, Long searchLimit, Date startFromDate, Date startToDate , HttpServerRequest request) throws Exception {

        init();

        UsageDataRecordsReadResponse usageDataRecordsReadResponse;

        if(msisdn == null || msisdn.isEmpty()){
            usageDataRecordsReadResponse =cmsClient.getUsageDataRecordsByAttribut( coId, csId, searchLimit,  startFromDate, startToDate,request);
        }else{
            usageDataRecordsReadResponse = cmsClient.getUsageDataRecordsByMsisdn(MsisdnHelper.msisdn32To261(msisdn), coId, csId, searchLimit,  startFromDate, startToDate,request);
        }

        return usageDataRecordsReadResponse;

    }

}
