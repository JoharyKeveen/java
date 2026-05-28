package com.client;

import com.client.lib.cms.models.ModCustomerWrite;
import com.client.lib.cms.services.ServiceCustomerWrite;
import com.client.lib.ericsson.ws_cil_5.customerwrite.CustomerWriteRequest;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPMessage;

public class CustomerWriteClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;

    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public CustomerWriteClient(String CMSUrl, String CMSUser , String CMSPassword ){
        this.CMSUrl         = CMSUrl;
        this.CMSUser        = CMSUser;
        this.CMSPassword    = CMSPassword;
    }

    public WsReponse setCustomerWriteInputAttribut(ModCustomerWrite modCustomerWrite, HttpServerRequest request) throws Exception{
        SoapCallResponse soapCallResponse   =   new SoapCallResponse();
        soapConnectionFactory               =   SOAPConnectionFactory.newInstance();
        soapConnection                      =   soapConnectionFactory.createConnection();

        SOAPMessage soapMessage             =   soapConnection.call(ServiceCustomerWrite.createSOAPRequest(modCustomerWrite,CMSUser,CMSPassword),CMSUrl);

        return  soapCallResponse.callSoapResponse(soapMessage,soapConnection,CustomerWriteRequest.class);

    }
}
