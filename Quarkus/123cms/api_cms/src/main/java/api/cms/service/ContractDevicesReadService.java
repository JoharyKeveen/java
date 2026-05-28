package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.ContractDevicesReadClient;
import com.client.lib.ericsson.ws_cmi_5.contractdevicesread.ContractDevicesReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.StringJoiner;

@ApplicationScoped
public class ContractDevicesReadService {
    ContractDevicesReadClient cmsClient;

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
        cmsClient = new ContractDevicesReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractDevicesReadResponse contractDevicesReadService(Long coId, String msisdn , HttpServerRequest request) throws Exception {


        init();
        ContractDevicesReadResponse contractDevicesReadResponse;

        if(msisdn==null || msisdn.isEmpty()){
            contractDevicesReadResponse = cmsClient.getContractDevicesReadByAttribut(coId,request);
        }else {
            contractDevicesReadResponse = cmsClient.getContractDevicesReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }


        return contractDevicesReadResponse;

    }
}
