package api.cms.adapters.services;

import api.cms.adapters.services.clients.ContractWriteClient;
import api.cms.adapters.services.clients.lib.CmsApplicationProperties;
import api.cms.domain.ContractWrite.ContractWriteResponse;
import api.cms.domain.ContractWrite.ModContractWrite;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.xml.soap.SOAPException;

@ApplicationScoped
public class ContractWriteService {

    ContractWriteClient cmsClient;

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
        cmsClient = new ContractWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractWriteResponse contractWriteServices (ModContractWrite mod) throws Exception {
        init();
        ContractWriteResponse contractWrite = cmsClient.setContractWriteByInputAttribut(mod);
        return contractWrite;
    }
}
