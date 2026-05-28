package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.AddressWriteClient;
import com.client.CustomerInfoWriteClient;
import com.client.lib.cms.models.ModAddressWrite;
import com.client.lib.cms.models.ModCustomerInfoWrite;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class CustomerInfoWriteService {
    CustomerInfoWriteClient cmsClient;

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
        cmsClient = new CustomerInfoWriteClient(
                cmsApplicationProperties.CMSDirectUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword(),
                cmsApplicationProperties.OriginHostname());
    }

    public WsReponse customerInfoWriteServices (ModCustomerInfoWrite modCustomerInfoWrite,  HttpServerRequest request) throws Exception {

        init();
        WsReponse customerInfoWrite = new WsReponse();
        if(modCustomerInfoWrite.getMsisdn() == null || modCustomerInfoWrite.getMsisdn().isEmpty()) {
            customerInfoWrite = cmsClient.setCustomerInfoWriteByInputAttribut(modCustomerInfoWrite,request);
        }else {
            customerInfoWrite = cmsClient.setCustomerInfoWriteByMsisdn(MsisdnHelper.msisdn32To261(modCustomerInfoWrite.getMsisdn()),request);
        }
        return customerInfoWrite;

    }

}
