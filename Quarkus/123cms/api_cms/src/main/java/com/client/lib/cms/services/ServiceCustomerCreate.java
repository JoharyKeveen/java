package com.client.lib.cms.services;

import com.client.lib.cms.models.ModCustomerCreate;
import com.client.lib.cms.services.utils.SoapService;
import com.client.lib.cms.services.utils.SoapUtils;
import com.client.lib.ericsson.ws_cil_5.customercreate.CustomerCreateRequest;
import com.client.lib.ericsson.ws_cil_5.customercreate.CustomerCreateResponse;
import com.client.lib.ericsson.ws_cil_5.customercreate.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.*;

public class ServiceCustomerCreate {
    public static final SOAPMessage createSOAPRequest(ModCustomerCreate mod, String cmsUser, String cmsPassword) throws ParserConfigurationException, JAXBException, SOAPException {
        CustomerCreateRequest customerCreateRequest = new CustomerCreateRequest();
        InputAttributes inputAttributes = new InputAttributes();
        inputAttributes.setCustomerNew(mod.getCustomerNew());
        inputAttributes.setPaymentArrangementWrite(mod.getPaymentArrangementWrite());
        inputAttributes.setAddresses(mod.getAddresses());
        inputAttributes.setCustomerWrite(mod.getCustomerWrite());
        customerCreateRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);

        customerCreateRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();

        JAXBContext jaxbContext = JAXBContext.newInstance(CustomerCreateRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(customerCreateRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CIL_5/customercreate";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("add","http://ericsson.com/services/ws_CIL_5/addresswrite");
        envelope.addNamespaceDeclaration("cus", serverURI);
        envelope.addNamespaceDeclaration("cus1","http://ericsson.com/services/ws_CIL_5/customernew");
        envelope.addNamespaceDeclaration("cus2","http://ericsson.com/services/ws_CIL_5/customerinfowrite");
        envelope.addNamespaceDeclaration("cus3","http://ericsson.com/services/ws_CIL_5/customerwrite");
        envelope.addNamespaceDeclaration("pay","http://ericsson.com/services/ws_CIL_5/paymentarrangementwrite");
        envelope.addNamespaceDeclaration("mon","http://lhsgroup.com/lhsws/money");
        serverURI = "http://ericsson.com/services/ws_CIL_5/sessionchange";
        envelope.addNamespaceDeclaration("ses", serverURI);
        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        soapBody.addDocument(document);
        // SOAP Header
        SOAPHeader soapHeader = envelope.getHeader();
        SOAPElement security =
                soapHeader.addChildElement("Security", "wsse", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd");
        SOAPElement usernameToken =
                security.addChildElement("UsernameToken", "wsse");
        usernameToken.addAttribute(new QName("xmlns:wsu"), "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd");
        SOAPElement username =
                usernameToken.addChildElement("Username", "wsse");
        username.addTextNode(cmsUser);
        SOAPElement password =
                usernameToken.addChildElement("Password", "wsse");
        password.setAttribute("Type", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText");
        password.addTextNode(cmsPassword);
        soapMessage.saveChanges();
        return soapMessage;
    }

    public final static CustomerCreateResponse getCustomerCreateResponse (ModCustomerCreate mod, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
       InputAttributes inputAttributes = new InputAttributes();
        inputAttributes.setCustomerNew(mod.getCustomerNew());
        inputAttributes.setAddresses(mod.getAddresses());
        inputAttributes.setPaymentArrangementWrite(mod.getPaymentArrangementWrite());
        inputAttributes.setCustomerWrite(mod.getCustomerWrite());
        return (CustomerCreateResponse) call(inputAttributes, CMSUrl, cmsUser, cmsPassword);
    }

    private final static Object call(final InputAttributes inputAttributes, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        CustomerCreateRequest request = new CustomerCreateRequest();
        request.setInputAttributes(inputAttributes);
        request.setSessionChangeRequest(SoapService.getSessionChange_ws_cil_5());
        return  SoapService.Call(request,WsReponse.class,"","", CMSUrl, cmsUser, cmsPassword);
    }
}
