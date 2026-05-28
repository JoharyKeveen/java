package com.client;


import api.cms.config.LogWrite;

import com.client.lib.cms.models.ModAddressWrite;
import com.client.lib.cms.services.ServiceAddressWrite;
import com.client.lib.ericsson.ws_cil_5.addresswrite.AddressWriteResponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;


public class AddressWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;


    public AddressWriteClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }


    public AddressWriteResponse setAddressWrite(ModAddressWrite modAddressWrite, HttpServerRequest request) throws Exception {
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();
        long duration =System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceAddressWrite.createSOAPRequest(modAddressWrite,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|AddressWrite",
                request.host(),
                request.headers().get("ORIGIN")
        );
        return (AddressWriteResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection, AddressWriteResponse.class);
    }

}
