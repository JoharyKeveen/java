package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import com.client.ProductChangeClient;
import com.client.lib.cms.models.ModProductChange;
import com.client.lib.ericsson.ws_cil_5.productchange.ProductChangeResponse;

import io.vertx.core.http.HttpServerRequest;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class ProductChangeService {
    ProductChangeClient cmsClient;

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
        cmsClient = new ProductChangeClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }
    public ProductChangeResponse productChangeResponseService (ModProductChange modProductChange, HttpServerRequest request) throws Exception {


        init();

        ProductChangeResponse productChangeResponse;

        if(modProductChange.getMsisdn() == null){
            productChangeResponse = cmsClient.getProductChangeByAttribut(modProductChange.getCoId(), modProductChange.getNewRpcode(), modProductChange.getSequenceOfServicesAndServicePackages(), request);
        }else{
            productChangeResponse = cmsClient.getproductChangeByMsisdn(MsisdnHelper.msisdn32To261(modProductChange.getMsisdn()),modProductChange,request);
        }


        return productChangeResponse;

    }
}
