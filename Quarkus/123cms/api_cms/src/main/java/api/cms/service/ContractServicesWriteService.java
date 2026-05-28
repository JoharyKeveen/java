package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.ContractServicesWriteClient;
import com.client.lib.cms.models.ModContractServicesWrite;
import com.client.lib.ericsson.ws_cil_5.contractserviceswrite.ContractServicesWriteResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractServicesWriteService {
    ContractServicesWriteClient cmsClient;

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
        cmsClient = new ContractServicesWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword(),
                cmsApplicationProperties.OriginHostname());
    }

    public ContractServicesWriteResponse contractServicesWriteService (ModContractServicesWrite mod,  HttpServerRequest request) throws Exception {

        init();
        ContractServicesWriteResponse contractServicesWriteResponse = new ContractServicesWriteResponse();
        if(mod.getMsisdn() == null || mod.getMsisdn().isEmpty()) {
            contractServicesWriteResponse = cmsClient.setContractServicesWriteResponseByInputAttribut(mod.getCoId(), mod.getServices(), request);
        }else {
            contractServicesWriteResponse = cmsClient.contractServicesWriteResponseByMsisdn(MsisdnHelper.msisdn32To261(mod.getMsisdn()), mod.getServices(), request);
        }
        return contractServicesWriteResponse;

    }

}
