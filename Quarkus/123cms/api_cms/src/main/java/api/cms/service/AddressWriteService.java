package api.cms.service;

import api.cms.config.CmsApplicationProperties;

import io.vertx.core.http.HttpServerRequest;
import com.client.AddressWriteClient;
import com.client.lib.cms.models.ModAddressWrite;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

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

    public AddressWriteResponse addressWriteService (ModAddressWrite modAddressWrite , HttpServerRequest request) throws Exception {

        init();
        AddressWriteResponse addressWriteResponse=cmsClient.setAddressWrite(modAddressWrite,request);
        return addressWriteResponse;

    }

}
