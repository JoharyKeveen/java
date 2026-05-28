package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.CustomerNewClient;
import com.client.lib.cms.models.ModCustomerNew;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class CustomerNewService {
    CustomerNewClient cmsClient;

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
        cmsClient = new CustomerNewClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public WsReponse customerNewResponseService (String msisdn, ModCustomerNew modCustomerNew, HttpServerRequest request) throws Exception {

        init();
        WsReponse customerNewResponse = new WsReponse();
        if(msisdn == null || msisdn.isEmpty()) {
            customerNewResponse = cmsClient.setCustomerNewByInputAttribut(modCustomerNew,request);
        }else {
            customerNewResponse = cmsClient.setCustomerNewByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }
        return customerNewResponse;

    }

}
