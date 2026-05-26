package api.cms.adapters.services;

import api.cms.adapters.services.clients.AllowedServiceReadClient;
import api.cms.adapters.services.clients.lib.CmsApplicationProperties;
import api.cms.domain.AllowedServiceRead.AllowedServicesReadResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.xml.soap.SOAPException;

@ApplicationScoped
public class AllowedServiceReadService {

    AllowedServiceReadClient cmsClient;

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
        cmsClient = new AllowedServiceReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public AllowedServicesReadResponse allowedServicesReadService(Long rpCode, Long rpVscode  ) throws Exception {
        init();
        AllowedServicesReadResponse allowedServicesReadResponse;
        allowedServicesReadResponse = cmsClient.getAllowedServicesReadByCode(rpCode, rpVscode);
        return allowedServicesReadResponse;

    }
}
