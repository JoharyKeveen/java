package com.client.lib.cms.services;

import com.client.lib.cms.services.utils.SoapService;


import com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread.ContractServiceParametersHistoryReadRequest;
import com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread.ContractServiceParametersHistoryReadResponse;
import com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread.InputAttributes;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;

public class ServiceContractServiceParametersHistoryRead {

    public final static SOAPMessage createSOAPRequest(Long coId, Long sncode, Long profileId, String cmsUser, String cmsPassword) throws Exception {
        ContractServiceParametersHistoryReadRequest contractServiceParametersHistoryReadRequest = new ContractServiceParametersHistoryReadRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(coId != null) inputAttributes.setCoId(coId);
        if(sncode != null) inputAttributes.setSncode(sncode);
        if(profileId != null) inputAttributes.setProfileId(profileId);
        contractServiceParametersHistoryReadRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        contractServiceParametersHistoryReadRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractServiceParametersHistoryReadRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(contractServiceParametersHistoryReadRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
        serverURI = "http://ericsson.com/services/ws_CMI_5/sessionchange";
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

    public final static ContractServiceParametersHistoryReadResponse getContractServiceParametersHistoryRead(Long coId, Long sncode, Long profileId, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        InputAttributes inputAttributes = new InputAttributes();
        if(coId != null) inputAttributes.setCoId(coId);
        if(sncode != null) inputAttributes.setSncode(sncode);
        if(profileId != null) inputAttributes.setProfileId(profileId);
        return (ContractServiceParametersHistoryReadResponse) call(inputAttributes, CMSUrl, cmsUser, cmsPassword);
    }

    private final static Object call(final InputAttributes inputAttributes, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        ContractServiceParametersHistoryReadRequest request = new ContractServiceParametersHistoryReadRequest();
        request.setInputAttributes(inputAttributes);
        request.setSessionChangeRequest(getSessionChange());
        return  SoapService.Call(request,ContractServiceParametersHistoryReadResponse.class,"","", CMSUrl, cmsUser, cmsPassword);
    }

    public static final SessionChangeRequest getSessionChange(){
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        return sessionChangeRequest;
    }

}
