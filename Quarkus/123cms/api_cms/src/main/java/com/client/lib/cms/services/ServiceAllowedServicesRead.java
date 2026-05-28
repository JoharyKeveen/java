package com.client.lib.cms.services;

import com.client.lib.cms.services.utils.SoapService;

import com.client.lib.ericsson.ws_cil_5.allowedservicesread.AllowedServicesReadRequest;
import com.client.lib.ericsson.ws_cil_5.allowedservicesread.AllowedServicesReadResponse;
import com.client.lib.ericsson.ws_cil_5.allowedservicesread.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;

public class ServiceAllowedServicesRead {
    public final static SOAPMessage createSOAPRequest(Long rpCode, Long rpVscode, String cmsUser, String cmsPassword) throws Exception {
        AllowedServicesReadRequest allowedServicesReadRequest = new AllowedServicesReadRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(rpCode != null) inputAttributes.setRpcode(rpCode);
        if(rpVscode != null) inputAttributes.setRpVscode(rpVscode);
        allowedServicesReadRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        allowedServicesReadRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(AllowedServicesReadRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(allowedServicesReadRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = " ";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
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

    public final static AllowedServicesReadResponse getAllowedServicesRead(Long rpCode, Long rpVscode, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        InputAttributes inputAttributes = new InputAttributes();
        if(rpCode != null) inputAttributes.setRpcode(rpCode);
        if(rpVscode != null) inputAttributes.setRpVscode(rpVscode);
        return (AllowedServicesReadResponse) call(inputAttributes, CMSUrl, cmsUser, cmsPassword);
    }

    private final static Object call( final InputAttributes inputAttributes, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        AllowedServicesReadRequest request = new AllowedServicesReadRequest();
        request.setInputAttributes(inputAttributes);
        request.setSessionChangeRequest(SoapService.getSessionChange_ws_cil_5());
        return  SoapService.Call(request,AllowedServicesReadResponse.class,"","", CMSUrl, cmsUser, cmsPassword);
    }
}
