package api.cms.adapters.services;

import api.cms.adapters.services.clients.AddressReadClient;
import api.cms.adapters.services.clients.lib.CmsApplicationProperties;
import api.cms.domain.AddressRead.AddressReadRequest;
import api.cms.domain.AddressRead.AddressReadResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.xml.soap.SOAPException;

@ApplicationScoped
public class AddressReadService implements api.cms.ports.AddressReadService {
    AddressReadClient cmsClient;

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
        cmsClient = new AddressReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public AddressReadResponse addressReadService (Long csId) throws Exception {

        init();
        AddressReadResponse addressReadResponse;
        addressReadResponse = cmsClient.getAdressByCsId(csId);
        return addressReadResponse;

    }

    @Override
    public AddressReadResponse addressRead(AddressReadRequest addressReadRequest) {
        try {
            return addressReadService(addressReadRequest.getInputAttributes().getCsId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
