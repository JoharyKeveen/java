package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import com.client.CustomerWriteClient;
import com.client.lib.cms.models.ModCustomerWrite;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class CustomerWriteService {

    CustomerWriteClient cmsClient;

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

    void cmsClientInit() throws SOAPException{
        cmsClient = new CustomerWriteClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword()
        );
    }

    public WsReponse setcustomerWrite(ModCustomerWrite modCustomerWrite, HttpServerRequest request) throws Exception{
        init();
        return cmsClient.setCustomerWriteInputAttribut(modCustomerWrite,request);
    }
}
