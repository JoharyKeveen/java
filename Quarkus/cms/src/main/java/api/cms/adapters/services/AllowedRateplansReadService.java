package api.cms.adapters.services;

import api.cms.adapters.services.clients.AllowedRateplansReadClient;
import api.cms.adapters.services.clients.lib.CmsApplicationProperties;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.xml.soap.SOAPException;
import api.cms.domain.AllowedRateplansRead.AllowedRateplansReadResponse;

@ApplicationScoped
public class AllowedRateplansReadService {
    AllowedRateplansReadClient cmsClient;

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
        cmsClient = new AllowedRateplansReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public AllowedRateplansReadResponse allowedRateplansReadService (String paymentMethodInd ) throws Exception {
        init();
        AllowedRateplansReadResponse allowedRateplansReadResponse;
        allowedRateplansReadResponse = cmsClient.getAllowedRateplansReadByPaymentMethod(paymentMethodInd);
        return allowedRateplansReadResponse;
    }

}
