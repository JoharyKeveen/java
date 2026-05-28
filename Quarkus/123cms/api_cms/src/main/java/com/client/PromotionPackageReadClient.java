package com.client;


import api.cms.config.LogWrite;
import com.client.lib.cms.services.ServicePromotionPackageRead;

import com.client.lib.ericsson.ws_cmi_5.promotionpackagesread.PromotionPackagesReadResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.util.Date;


public class PromotionPackageReadClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public PromotionPackageReadClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public PromotionPackagesReadResponse getPromotionPackagesReadByAttribut(Date cpEffectiveDate, Long ppPurpose, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServicePromotionPackageRead.createSOAPRequest(cpEffectiveDate,ppPurpose,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                ppPurpose.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|PromotionPackagesRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse =new SoapCallResponse();
        return (PromotionPackagesReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,PromotionPackagesReadResponse.class);
    }
}
