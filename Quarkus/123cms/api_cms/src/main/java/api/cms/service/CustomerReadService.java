package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CustomerReadClient;
import com.client.lib.ericsson.ws_cil_5.customerread.CustomerReadResponse;
import org.apache.commons.lang3.StringUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class CustomerReadService {

    CustomerReadClient cmsClient;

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
        cmsClient = new CustomerReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword(),
                cmsApplicationProperties.OriginHostname());
    }

    public CustomerReadResponse customerRead (Long csId, String msisdn, HttpServerRequest request) throws Exception {

        init();
        CustomerReadResponse customerReadResponse;

        if(StringUtils.isBlank(msisdn)){
            customerReadResponse = cmsClient.getCustomerReadByCsId(csId,request);
        }else{
            customerReadResponse = cmsClient.getCustomerReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }

        return customerReadResponse;

    }
}
