package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.BalanceHistoryReadClient;
import com.client.lib.ericsson.ws_cmi_5.balancehistoryread.BalanceHistoryReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Date;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class BalanceHistoryReadService {
    BalanceHistoryReadClient cmsClient;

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
        cmsClient = new BalanceHistoryReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public BalanceHistoryReadResponse balanceHistoryRead (String msisdn,Long csId, Long coId, Long sncode,
                                                                    String sncodePub, Date snapFromDate,
                                                                    Date snapEndDate , HttpServerRequest request) throws Exception {


        init();
        BalanceHistoryReadResponse balanceHistoryReadResponse;

        if(msisdn == null || msisdn.isEmpty()){
            balanceHistoryReadResponse =cmsClient.getBalanceReadHistoryReadByAttribut(csId,coId,sncode,sncodePub,snapFromDate,snapEndDate,request);
        }else{
            balanceHistoryReadResponse = cmsClient.getBalanceHistoryReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }



        return balanceHistoryReadResponse;
    }
}
