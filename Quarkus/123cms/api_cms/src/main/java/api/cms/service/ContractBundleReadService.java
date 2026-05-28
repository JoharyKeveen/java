package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;

import com.client.lib.ericsson.ws_cil_5.contractbundleread.ContractBundleReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractBundleReadService {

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

    public ContractBundleReadResponse contractBundleReadService(Long coId, String msisdn , HttpServerRequest request) throws Exception {


        init();
        ContractBundleReadResponse contractBundleReadResponse;

        if(msisdn==null || msisdn.isEmpty()){
            contractBundleReadResponse = cmsClient.getcontractBundleReadByCoId(coId,request);
        }else {
            contractBundleReadResponse = cmsClient.getcontractBundleReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }

        return contractBundleReadResponse;

    }
}
