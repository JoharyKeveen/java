package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import io.vertx.core.http.HttpServerRequest;
import com.client.PromotionPackageReadClient;
import com.client.lib.ericsson.ws_cmi_5.promotionpackagesread.PromotionPackagesReadResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Date;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class PromotionPackagesReadService {
    PromotionPackageReadClient cmsClient;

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
        cmsClient = new PromotionPackageReadClient(
                cmsApplicationProperties.CMSUrl(),
                cmsApplicationProperties.CMSUser(),
                cmsApplicationProperties.CMSPassword());
    }

    public PromotionPackagesReadResponse promotionPackagesRead (Date cpEffectiveDate, Long ppPurpose , HttpServerRequest request) throws Exception {


        init();

        PromotionPackagesReadResponse promotionPackagesReadResponse;

        promotionPackagesReadResponse =cmsClient.getPromotionPackagesReadByAttribut(cpEffectiveDate,ppPurpose,request);


        return promotionPackagesReadResponse;

    }
}
