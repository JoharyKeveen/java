package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;
import com.client.ContractServiceReadClient;
import com.client.lib.ericsson.ws_cil_5.contractservicesread.ContractServicesReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.QueryParam;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractServiceReadService {

    ContractServiceReadClient cmsClient;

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
        cmsClient = new ContractServiceReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractServicesReadResponse contractServicesReadservice(Long coId,  String msisdn, Long sncode, Long profileId, HttpServerRequest request) throws Exception{


        init();
        ContractServicesReadResponse contractServicesReadResponse;

        if(msisdn==null || msisdn.isEmpty()){
            contractServicesReadResponse = cmsClient.getContractServiceReadByCsId(coId,sncode,profileId,request);
        }else {
            contractServicesReadResponse = cmsClient.getContractServiceReadByMsisdn(msisdn,sncode,profileId,request);
        }



        return contractServicesReadResponse;

    }

}
