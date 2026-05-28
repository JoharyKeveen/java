package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.ContractServiceParameterWriteClient;
import com.client.lib.cms.models.ModContractServiceParametersWrite;
import com.client.lib.ericsson.ws_cmi_5.contractwrite.ContractWriteResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractServiceParameterWriteService {
    ContractServiceParameterWriteClient cmsClient;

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
        cmsClient = new ContractServiceParameterWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public WsReponse ContractServiceParameterWrite (ModContractServiceParametersWrite mod, HttpServerRequest request) throws Exception {

        init();
        WsReponse contractServiceParameterWrite = new WsReponse();
        if(mod.getMsisdn() == null || mod.getMsisdn().isEmpty()) {
            contractServiceParameterWrite = cmsClient.setContractServiceParameterWriteByInputAttribut(mod,request);
        }else {
            contractServiceParameterWrite = cmsClient.setContractServiceParameterWriteByMsisdn(MsisdnHelper.msisdn32To261(mod.getMsisdn()),request);
        }
        return contractServiceParameterWrite;

    }

}
