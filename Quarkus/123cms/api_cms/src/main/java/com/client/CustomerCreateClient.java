package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.models.ModCustomerCreate;
import com.client.lib.cms.services.ServiceCustomerCreate;
import com.client.lib.ericsson.ws_cil_5.customercreate.CustomerCreateResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

public class CustomerCreateClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnection soapConnection;
    SOAPConnectionFactory soapConnectionFactory;

    public CustomerCreateClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;


    }

    public CustomerCreateResponse customerCreateResponseByInputAttribut(ModCustomerCreate mod, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration =System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceCustomerCreate.createSOAPRequest(mod, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CustomerCreateResponse",
                request.host(),
                request.headers().get("ORIGIN")
        );
        SoapCallResponse soapCallResponse= new SoapCallResponse();
        return (CustomerCreateResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, CustomerCreateResponse.class);
    }

}
