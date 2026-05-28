package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CustomerSearchClient;
import com.client.lib.ericsson.ws_cil_5.customerssearch.CustomersSearchResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class CustomerSearchService {

    CustomerSearchClient cmsClient;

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
        cmsClient = new CustomerSearchClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public CustomersSearchResponse customerSearch (String msisdn, String adrIdno, String csCode,String csIdPub, String adrLname, String adrFname, Boolean flagCase, String partyType, String csStatus, Long srchCount , HttpServerRequest request) throws Exception {


        init();

        CustomersSearchResponse customersSearchResponse;

        if(msisdn == null || msisdn.isEmpty()){
            customersSearchResponse =cmsClient.getCustomerSearchByAttribut(adrIdno,csCode,csIdPub,adrLname,adrFname,flagCase,partyType,csStatus,srchCount,request);
        }else{
            customersSearchResponse = cmsClient.getCustomerSearchByMsisdn(msisdn,request);
        }

        return customersSearchResponse;

    }
}
