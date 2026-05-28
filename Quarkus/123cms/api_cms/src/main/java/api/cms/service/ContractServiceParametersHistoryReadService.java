package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;
import com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread.ContractServiceParametersHistoryReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.io.IOException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractServiceParametersHistoryReadService {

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

    public ContractServiceParametersHistoryReadResponse contractServiceParametersHistoryReadService(Long coId, String msisdn, Long sncode, Long profileId,  HttpServerRequest request) throws Exception {


        init();
        ContractServiceParametersHistoryReadResponse contractServiceParametersHistoryReadResponse;

        if(msisdn==null || msisdn.isEmpty()) {
                contractServiceParametersHistoryReadResponse = cmsClient.getContractServiceParametersHistoryReadByCoId(coId,sncode, profileId,request);

        }else {
            contractServiceParametersHistoryReadResponse = cmsClient.getContractServiceParametersHistoryReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),sncode, profileId,request);
        }



        return contractServiceParametersHistoryReadResponse;

    }
}
