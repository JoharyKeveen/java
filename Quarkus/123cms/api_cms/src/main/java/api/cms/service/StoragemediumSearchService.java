package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.StorageMediumSearchClient;
import com.client.lib.ericsson.ws_cmi_5.storagemediumsearch.StorageMediumSearchResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class StoragemediumSearchService {


    StorageMediumSearchClient cmsClient;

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
        cmsClient = new StorageMediumSearchClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public StorageMediumSearchResponse storageMediumSearch (String msisdn,String stmedno , HttpServerRequest request) throws Exception {

        init();

        StorageMediumSearchResponse storageMediumSearchResponse;

        storageMediumSearchResponse =cmsClient.getStorageMediumSearch(msisdn,stmedno,request);



        return storageMediumSearchResponse;

    }
}
