package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.DntypesRequest;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.StatusesRequest;
import io.vertx.core.http.HttpServerRequest;
import com.client.GenericDirectoryNumberSearchClient;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.GenericDirectoryNumberSearchResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.math.BigInteger;
import java.util.StringJoiner;

@ApplicationScoped
public class GenericDirectoryNumberSearchService {
    com.client.GenericDirectoryNumberSearchClient cmsClient;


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
        cmsClient = new GenericDirectoryNumberSearchClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }
    public GenericDirectoryNumberSearchResponse genericDirectoryNumberSearch (String dirnum, StatusesRequest dnstatus, Long plcode, Long npcode, Long submId, Long csId, Long hlcode, DntypesRequest dntypes, BigInteger searchCount, HttpServerRequest request) throws Exception {

        init();
        GenericDirectoryNumberSearchResponse genericDirectoryNumberSearchResponse;

        if(dirnum==null || dirnum.isEmpty()){
            return null;
        }else {
            return cmsClient.getGenericDirectoryNumberSearch(dirnum,dnstatus, plcode, npcode, submId, null, hlcode, dntypes,searchCount,request);
        }



    }
}
