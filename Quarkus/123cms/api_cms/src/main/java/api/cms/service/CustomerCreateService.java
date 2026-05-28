package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.CMSClient;
import com.client.CustomerCreateClient;
import com.client.lib.cms.models.ModCustomerCreate;
import com.client.lib.ericsson.ws_cil_5.customercreate.CustomerCreateResponse;
import com.client.lib.ericsson.ws_cil_5.customerinforead.CustomerInfoReadResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class CustomerCreateService {
    CustomerCreateClient cmsClient;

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
        cmsClient = new CustomerCreateClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public CustomerCreateResponse customerCreateResponseService (ModCustomerCreate mod, HttpServerRequest request) throws Exception {
        init();
        return cmsClient.customerCreateResponseByInputAttribut(mod, request);
    }
}
