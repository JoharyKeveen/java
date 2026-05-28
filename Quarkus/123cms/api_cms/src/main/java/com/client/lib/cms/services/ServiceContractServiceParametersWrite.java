package com.client.lib.cms.services;

import com.client.lib.cms.models.ModContractServiceParametersWrite;
import com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite.ContractServiceParametersWriteRequest;
import com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite.ParamValuesRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;

public class ServiceContractServiceParametersWrite {

    public final static SOAPMessage createSOAPRequest(ModContractServiceParametersWrite mod, String cmsUser, String cmsPassword) throws Exception {
        ContractServiceParametersWriteRequest contractServiceParametersWriteRequest = new ContractServiceParametersWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(mod.getCoId() != null) inputAttributes.setCoId(mod.getCoId());
        if(mod.getSnCode() != null) inputAttributes.setSncode(mod.getSnCode());
        if(mod.getProfileId() != null) inputAttributes.setProfileId(mod.getProfileId());
        ParamValuesRequest paramValuesRequest = new ParamValuesRequest();
        if(mod.getParamValuesListpartRequests() != null) {
            paramValuesRequest.getItem().addAll(mod.getParamValuesListpartRequests());
        }
        if(paramValuesRequest != null)  inputAttributes.setParamValues(paramValuesRequest);

        //end addressWrite InputAttribut
        contractServiceParametersWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        contractServiceParametersWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractServiceParametersWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(contractServiceParametersWriteRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "";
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
}
