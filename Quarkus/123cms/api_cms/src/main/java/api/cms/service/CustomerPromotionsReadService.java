package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;
import com.client.CustomerPromotionsReadClient;
import com.client.lib.ericsson.ws_cil_5.customerinforead.CustomerInfoReadResponse;
import com.client.lib.ericsson.ws_cmi_5.customerpromotionsread.CustomerPromotionsReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Date;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class CustomerPromotionsReadService {

    CustomerPromotionsReadClient cmsClient;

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
        cmsClient = new CustomerPromotionsReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public CustomerPromotionsReadResponse customerPromotionsRead ( String msisdn,Long csId, Date dateTo , Long ppPurpose, HttpServerRequest request) throws Exception {


        init();
        CustomerPromotionsReadResponse customerPromotionsReadResponse;

        if(msisdn == null || msisdn.isEmpty()){
            customerPromotionsReadResponse =cmsClient.getCustomerPromotionsReadByCsId(csId,dateTo,ppPurpose,request);
        }else{
            customerPromotionsReadResponse = cmsClient.getCustomerPromotionsReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),dateTo,ppPurpose,request);
        }


        return customerPromotionsReadResponse;
    }


}
