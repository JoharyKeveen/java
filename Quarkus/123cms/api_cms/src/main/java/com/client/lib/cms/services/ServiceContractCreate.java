package com.client.lib.cms.services;

import api.cms.helper.Helper;
import com.client.lib.cms.models.ModContractCreate;
import com.client.lib.cms.services.utils.SoapUtils;
import com.client.lib.ericsson.ws_cil_5.contractcreate.ContractCreateRequest;
import com.client.lib.ericsson.ws_cil_5.contractcreate.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;


public class ServiceContractCreate {
    public final static SOAPMessage createSOAPRequest(ModContractCreate mod,String cmsUser, String cmsPassword ) throws Exception {
        ContractCreateRequest contractCreateRequest = new ContractCreateRequest();
        InputAttributes inputAttributes = new InputAttributes();
        inputAttributes.setContractNew(mod.getContractNew());
        inputAttributes.setContractDeviceAdd(mod.getContractDeviceAdd());
        inputAttributes.setContractServicesAdd(mod.getContractServicesAdd());
        inputAttributes.setServiceResources(mod.getServiceResources());
        inputAttributes.setServiceParameters(mod.getServiceParameters());
        inputAttributes.setContractWrite(mod.getContractWrite());
        contractCreateRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        contractCreateRequest.setSessionChangeRequest(sessionChangeRequest);

        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractCreateRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(contractCreateRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CIL_5/contractcreate";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
        envelope.addNamespaceDeclaration("con1","http://ericsson.com/services/ws_CIL_5/contractnew");
        envelope.addNamespaceDeclaration("con2","http://ericsson.com/services/ws_CIL_5/contractdeviceadd");
        envelope.addNamespaceDeclaration("con3","http://ericsson.com/services/ws_CIL_5/contractservicesadd");
        envelope.addNamespaceDeclaration("con4","http://ericsson.com/services/ws_CIL_5/contractserviceresourceswrite");
        envelope.addNamespaceDeclaration("con5","http://ericsson.com/services/ws_CIL_5/contractserviceparameterswrite");
        envelope.addNamespaceDeclaration("con6","http://ericsson.com/services/ws_CIL_5/contractwrite");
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
        System.out.println("request:  " + Helper.soapMessageToString(soapMessage));
        return soapMessage;
    }


}
