package api.cms.service;

import api.cms.config.CmsApplicationProperties;
import api.cms.helper.Log;
import api.cms.helper.MsisdnHelper;
import io.vertx.core.http.HttpServerRequest;
import com.client.TicklersSearchClient;
import com.client.lib.ericsson.ws_cmi_5.ticklerssearch.TicklersSearchResponse;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.soap.SOAPException;
import java.util.Date;
import java.util.Optional;
import java.util.StringJoiner;

@ApplicationScoped
public class TicklersSearchService {


        TicklersSearchClient ticklerSearchClient;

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
            ticklerSearchClient = new TicklersSearchClient(
                    cmsApplicationProperties.CMSUrl(),
                    cmsApplicationProperties.CMSUser(),
                    cmsApplicationProperties.CMSPassword());
        }

        public TicklersSearchResponse ticklersSearchService ( Long csId, String coId, String msisdn,Date fromCreationDate, Date toCreationDate, HttpServerRequest request) throws Exception {


            init();
            TicklersSearchResponse ticklersSearchResponse;

            if(msisdn==null || msisdn.isEmpty()){
                ticklersSearchResponse = ticklerSearchClient.getTicklerSearchByAttribut(csId,coId,fromCreationDate,toCreationDate,request);
            }else {
                ticklersSearchResponse = ticklerSearchClient.getTicklerSearchByMsisdn(MsisdnHelper.msisdn32To261(msisdn),request);
            }


            return ticklersSearchResponse;

        }

    }
