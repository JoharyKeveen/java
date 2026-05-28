package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.services.ServiceStorageMediumSearch;

import com.client.lib.ericsson.ws_cmi_5.storagemediumsearch.StorageMediumSearchResponse;
import io.vertx.core.http.HttpServerRequest;;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

public class StorageMediumSearchClient {

        String CMSUrl;
        String CMSUser;
        String CMSPassword;
        SOAPConnectionFactory soapConnectionFactory;
        SOAPConnection soapConnection;

        public StorageMediumSearchClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
            this.CMSUrl = CMSUrl;
            this.CMSUser = CMSUser;
            this.CMSPassword = CMSPassword;
        }


        public StorageMediumSearchResponse getStorageMediumSearch(String msisdn, String stmedno, HttpServerRequest request) throws Exception {
            SoapCallResponse soapCallResponse=new SoapCallResponse();
            soapConnectionFactory = SOAPConnectionFactory.newInstance();
            soapConnection = soapConnectionFactory.createConnection();

            long duration                     = System.currentTimeMillis();
            SOAPMessage soapResponse = soapConnection.call(ServiceStorageMediumSearch.createSOAPRequest(msisdn,stmedno,CMSUser, CMSPassword), CMSUrl);
            LogWrite.writeLog(
                    msisdn,
                    request.absoluteURI(),
                    duration,
                    request.response().getStatusMessage(),
                    request.response().getStatusCode(),
                    "SOAP CALL|StorageMediumSearch",
                    request.host(),
                    request.headers().get("ORIGIN")
            );

            return (StorageMediumSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,StorageMediumSearchResponse.class);
        }

}
