package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.ContractServiceResourcesWriteClient;
import com.client.CustomerInfoWriteClient;
import com.client.lib.cms.models.ModContractServiceResourcesWrite;
import com.client.lib.cms.models.ModCustomerInfoWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractServiceResourcesWriteService {
    ContractServiceResourcesWriteClient cmsClient;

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
        cmsClient = new ContractServiceResourcesWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public WsReponse contractServiceResourcesWriteServ (ModContractServiceResourcesWrite mod, HttpServerRequest request) throws Exception {

        init();
        return  cmsClient.contractServiceResourcesWriteByInputAttribut(mod,request);
    }
}
