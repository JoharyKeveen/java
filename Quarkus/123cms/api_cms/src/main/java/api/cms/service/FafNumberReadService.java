package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.FafNuberReadClient;
import com.client.lib.ericsson.ws_cmi_5.fafnumberread.FafNumberReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.StringJoiner;

@ApplicationScoped
public class FafNumberReadService {
    FafNuberReadClient cmsClient;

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
        cmsClient = new FafNuberReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public FafNumberReadResponse fafNumberRead (String msisdn,Long coId , HttpServerRequest request) throws Exception {
        init();

        FafNumberReadResponse fafNumberReadResponse;

        if(msisdn == null || msisdn.isEmpty()){
            fafNumberReadResponse = cmsClient.getFafNumberReadByAttribut(coId,request);
        }else{
            fafNumberReadResponse = cmsClient.getFafNumberReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }

        return fafNumberReadResponse;

    }
}
