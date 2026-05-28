package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.ContractServiceParametersReadClient;
import com.client.lib.ericsson.ws_cil_5.contractserviceparametersread.ContractServiceParametersReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractServiceParametersReadService {

    ContractServiceParametersReadClient cmsClient;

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
        cmsClient = new ContractServiceParametersReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractServiceParametersReadResponse contractServiceParametersReadService(Long coId,String msisdn,Long sncode,Long profileId, Long spcode , HttpServerRequest request) throws Exception {


        init();
        ContractServiceParametersReadResponse contractServiceParametersReadResponse;

        if(msisdn==null || msisdn.isEmpty()) {
            contractServiceParametersReadResponse = cmsClient.getContractServiceParametersReadByAttribut(coId,sncode, profileId, spcode,request);
        }else {
            contractServiceParametersReadResponse = cmsClient.getContractServiceParametersReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),sncode,profileId,spcode,request);
        }


        return contractServiceParametersReadResponse;

    }
}
