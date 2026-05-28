package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.BalanceReadClient;
import com.client.CMSClient;
import com.client.lib.ericsson.ws_cil_5.balancesread.BalancesReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class BalancesReadService {
    BalanceReadClient cmsClient;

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
        cmsClient = new BalanceReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public BalancesReadResponse balancesReadService( String msisdn,Long coId, HttpServerRequest request) throws Exception {


        init();
        BalancesReadResponse balancesReadResponse;

        if(msisdn==null || msisdn.isEmpty()){
            balancesReadResponse = cmsClient.getBalanceReadByCoId(coId,request);
        }else {
            balancesReadResponse = cmsClient.getBalanceReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }

        return balancesReadResponse;

    }
}
