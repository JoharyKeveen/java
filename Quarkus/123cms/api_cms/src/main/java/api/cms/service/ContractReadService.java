package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractReadService {
    com.client.CMSClient cmsClient;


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
        cmsClient = new CMSClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractReadResponse contractReadService (Long coId, String msisdn , HttpServerRequest request) throws Exception {


        init();
        ContractReadResponse contractReadResponse;
        msisdn = MsisdnHelper.msisdn32To261(msisdn);

        if(coId==null){
            contractReadResponse = cmsClient.getContractReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);

        }else {
            contractReadResponse = cmsClient.getContractReadByCoId(coId,request);

        }


        return contractReadResponse;

    }
}
