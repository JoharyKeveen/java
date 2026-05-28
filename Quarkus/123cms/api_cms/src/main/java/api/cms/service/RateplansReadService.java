package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.RateplansReadClient;
import com.client.lib.ericsson.ws_cmi_5.rateplansread.RateplansReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class RateplansReadService {

    RateplansReadClient cmsClient;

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
        cmsClient = new RateplansReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public RateplansReadResponse rateplansRead (Long rpCode, String msisdn,String rpcodePub , HttpServerRequest request) throws Exception {

        init();

        RateplansReadResponse rateplansReadResponse;

        if(msisdn == null || msisdn.isEmpty()){
            rateplansReadResponse =cmsClient.getRateplansReadByAttribut(rpCode,rpcodePub,request);
        }else{
            rateplansReadResponse = cmsClient.getRateplansReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }


        return rateplansReadResponse;

    }
}
