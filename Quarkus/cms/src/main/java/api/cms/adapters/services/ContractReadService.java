package api.cms.adapters.services;

import api.cms.adapters.services.clients.ContractReadClient;
import api.cms.adapters.services.clients.lib.CmsApplicationProperties;
import api.cms.adapters.services.clients.lib.MsisdnHelper;
import api.cms.domain.ContractRead.ContractReadResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.xml.soap.SOAPException;

@ApplicationScoped
public class ContractReadService {
    ContractReadClient cmsClient;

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

    void cmsClientInit() throws SOAPException, SOAPException {
        cmsClient = new ContractReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractReadResponse contractReadServiceMsisdn (String msisdn ) throws Exception {
        init();
        ContractReadResponse contractReadResponse;
        msisdn = MsisdnHelper.msisdn32To261(msisdn);
        contractReadResponse = cmsClient.getContractReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn));
        return contractReadResponse;

    }

    public ContractReadResponse contractReadServiceCoId (Long coId) throws Exception {
        init();
        ContractReadResponse contractReadResponse;
        contractReadResponse = cmsClient.getContractReadByCoId(coId);
        return contractReadResponse;

    }
}
