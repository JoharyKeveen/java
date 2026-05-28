package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;
import com.client.ContractPrepaidDataReadClient;
import com.client.lib.ericsson.ws_cmi_5.contractprepaiddataread.ContractPrepaidDataReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractPrepaidDataReadService {
    ContractPrepaidDataReadClient cmsClient;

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
        cmsClient = new ContractPrepaidDataReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractPrepaidDataReadResponse contractPrepaidDataReadService (Long coId, String msisdn , HttpServerRequest request) throws Exception {


        init();
        ContractPrepaidDataReadResponse contractPrepaidDataReadResponse;

        if(msisdn==null || msisdn.isEmpty()){
            contractPrepaidDataReadResponse = cmsClient.getContractPrepaidDataReadByCoId(coId,request);
        }else {
            contractPrepaidDataReadResponse = cmsClient.getContractPrepaidDataReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }

        return contractPrepaidDataReadResponse;

    }
}
