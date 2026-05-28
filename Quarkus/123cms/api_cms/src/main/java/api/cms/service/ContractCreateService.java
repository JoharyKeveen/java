package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.ContractCreateClient;
import com.client.lib.cms.models.ModContractCreate;
import com.client.lib.ericsson.ws_cil_5.contractcreate.ContractCreateResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractCreateService {
    ContractCreateClient cmsClient;
    @Inject
    CmsApplicationProperties cmsApplicationProperties;

    void init(){
        try {
            cmsClientInit();
        }
        catch (SOAPException exception){
            System.out.println("CMS ERROR CAUSE: " + exception.getCause() + " WITH MESSAGE: " + exception.getMessage());
        }
    }

    void cmsClientInit() throws SOAPException {
        cmsClient = new ContractCreateClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractCreateResponse contractCreateResponse (ModContractCreate mod, HttpServerRequest request) throws Exception {
        init();
        return cmsClient.getContractCreate(mod, request);
    }
}
