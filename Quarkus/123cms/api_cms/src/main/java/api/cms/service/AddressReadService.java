package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;
import com.client.lib.ericsson.ws_cil_5.addressread.AddressReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;

@ApplicationScoped
public class AddressReadService {

    com.client.CMSClient cmsClient;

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
        cmsClient = new CMSClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public  AddressReadResponse addressReadService (String msisdn, Long csId , HttpServerRequest request) throws Exception {


        init();
        AddressReadResponse addressReadResponse;

        if(msisdn==null || msisdn.isEmpty()){
            addressReadResponse = cmsClient.getAdressByCsId(csId,request);
        }else {
            addressReadResponse = cmsClient.getAdressByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }

        return addressReadResponse;

    }

}
