package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.ContractRessourcesReplaceClient;
import com.client.lib.cms.models.ModContractResourcesReplace;
import com.client.lib.ericsson.ws_cil_5.contractresourcesreplace.ContractResourcesReplaceResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ContractRessourcesReplaceService {
    ContractRessourcesReplaceClient cmsClient;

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
        cmsClient = new ContractRessourcesReplaceClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword(),
                cmsApplicationProperties.OriginHostname());
    }

    public ContractResourcesReplaceResponse contractResourcesReplaceService (ModContractResourcesReplace mod, HttpServerRequest request) throws Exception {

        init();
        ContractResourcesReplaceResponse contractResourcesReplaceResponse = new ContractResourcesReplaceResponse();
        if(mod.getMsisdn() == null || mod.getMsisdn().isEmpty()) {
            contractResourcesReplaceResponse = cmsClient.setContractRessourcesReplaceClientByInputAttribut(mod.getCoId(), mod.getOldResNum(), mod.getResId(), request);
        }else {
            contractResourcesReplaceResponse = cmsClient.setContractRessourcesReplaceClientByMsisdn(MsisdnHelper.msisdn32To261(mod.getMsisdn()), mod.getOldResNum(), mod.getResId(), request);
        }
        return contractResourcesReplaceResponse;

    }

}
