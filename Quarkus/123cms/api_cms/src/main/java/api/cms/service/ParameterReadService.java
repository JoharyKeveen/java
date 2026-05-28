package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CustomerReadClient;
import com.client.ParameterReadClient;
import com.client.lib.ericsson.ws_cil_5.customerread.CustomerReadResponse;
import com.client.lib.ericsson.ws_cmi_5.parameterread.ParameterReadResponse;
import org.apache.commons.lang3.StringUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.StringJoiner;

@ApplicationScoped
public class ParameterReadService {
    ParameterReadClient cmsClient;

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
        cmsClient = new ParameterReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }
    public ParameterReadResponse parameterRead ( String msisdn,Long coId,Long sncode, Long profileId,HttpServerRequest request) throws Exception {


        init();

        ParameterReadResponse parameterReadResponse;

        if(StringUtils.isBlank(msisdn)){
            parameterReadResponse = cmsClient.getParameterReadByAttribut(coId,sncode, profileId,request);
        }else{
            parameterReadResponse = cmsClient.getParameterReadByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
        }


        return parameterReadResponse;

    }
}
