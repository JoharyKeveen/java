package api.cms.service;



import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.CMSClient;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;


@ApplicationScoped
public class ContractsSearchService {

    CMSClient cmsClient;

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

    public ContractsListpartResponse contractsSearchCurrent (String csIdPub, String msisdn, String stmedno, Long csId, Long coStatus, Long srchCount, String dirnum, String searcher, String adrEmail,HttpServerRequest request) throws Exception {

        init();
        ContractsListpartResponse contractsListpartResponse = cmsClient.contractsSearchService(csIdPub,msisdn,stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail,request);
        return contractsListpartResponse;
    }

    public ContractsSearchResponse contractsSearch (String csIdPub, String msisdn, String stmedno, Long csId, Long coStatus, Long srchCount, String dirnum, String searcher, String adrEmail, HttpServerRequest request) throws Exception {

        init();
        ContractsSearchResponse contractsSearchResponse = cmsClient.contractsSearchAll(csIdPub,MsisdnHelper.msisdn32To261(msisdn),stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail,request);

        return contractsSearchResponse;
    }

}

