package api.cms.adapters.services;

import api.cms.adapters.services.clients.ContractSearchClient;
import api.cms.adapters.services.clients.lib.CmsApplicationProperties;
import api.cms.adapters.services.clients.lib.MsisdnHelper;
import api.cms.domain.ContractsSearchService.ContractsListpartResponse;
import api.cms.domain.ContractsSearchService.ContractsSearchResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.xml.soap.SOAPException;

@ApplicationScoped
public class ContractSearchService {

    ContractSearchClient cmsClient;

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
        cmsClient = new ContractSearchClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public ContractsListpartResponse contractsSearchCurrent (String csIdPub, String msisdn, String stmedno, Long csId, Long coStatus, Long srchCount, String dirnum, String searcher, String adrEmail) throws Exception {

        init();
        ContractsListpartResponse contractsListpartResponse = cmsClient.contractsSearchService(csIdPub,msisdn,stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail);
        return contractsListpartResponse;
    }

    public ContractsSearchResponse contractsSearch (String csIdPub, String msisdn, String stmedno, Long csId, Long coStatus, Long srchCount, String dirnum, String searcher, String adrEmail) throws Exception {

        init();
        ContractsSearchResponse contractsSearchResponse = cmsClient.contractsSearchAll(csIdPub, MsisdnHelper.msisdn32To261(msisdn),stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail);

        return contractsSearchResponse;
    }
}
