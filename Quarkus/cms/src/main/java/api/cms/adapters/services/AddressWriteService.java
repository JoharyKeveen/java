package api.cms.adapters.services;

import api.cms.adapters.services.clients.AddressWriteClient;
import api.cms.adapters.services.clients.lib.CmsApplicationProperties;
import api.cms.domain.AddressWrite.AddressWriteResponse;
import api.cms.domain.AddressWrite.ModAddressWrite;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.xml.soap.SOAPException;

@ApplicationScoped
public class AddressWriteService {
    AddressWriteClient cmsClient;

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
        cmsClient = new AddressWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public AddressWriteResponse addressWriteService (ModAddressWrite modAddressWrite ) throws Exception {

        init();
        AddressWriteResponse addressWriteResponse=cmsClient.setAddressWrite(modAddressWrite);
        return addressWriteResponse;

    }
}
