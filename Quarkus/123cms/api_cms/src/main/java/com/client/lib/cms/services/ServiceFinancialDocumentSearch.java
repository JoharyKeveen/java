package com.client.lib.cms.services;

import api.cms.helper.Helper;
import com.client.lib.ericsson.ws_cil_4.financialdocumentsearch.DocTypesRequest;
import com.client.lib.ericsson.ws_cil_4.financialdocumentsearch.FinancialDocumentSearchRequest;
import com.client.lib.ericsson.ws_cil_4.financialdocumentsearch.InputAttributes;
import com.client.lib.ericsson.ws_cil_4.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_4.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_4.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import java.math.BigInteger;

public class ServiceFinancialDocumentSearch {
    public final static SOAPMessage createSOAPRequest(Long csId,Integer resultLimit, String ref, String documentStatus , String cmsUser, String cmsPassword) throws Exception {
        FinancialDocumentSearchRequest financialDocumentSearchRequest = new FinancialDocumentSearchRequest();
        resultLimit = (resultLimit == null || resultLimit <=0)? 1 :resultLimit;
        InputAttributes inputAttributes = new InputAttributes();
        if(csId != null && csId >= 0) inputAttributes.setCsId(csId);
        DocTypesRequest docTypes = new DocTypesRequest();
        docTypes.getDocType().add("IN");
        if(documentStatus != null) inputAttributes.setDocumentStatus(documentStatus);
        inputAttributes.setDocTypes(docTypes);
        inputAttributes.setResultLimit(new BigInteger(String.valueOf(resultLimit)));
        inputAttributes.setOrdrRefDate("d");
        if(ref != null) inputAttributes.setDocumentCode(ref);
        financialDocumentSearchRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        financialDocumentSearchRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(FinancialDocumentSearchRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(financialDocumentSearchRequest,document);

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();

        SOAPPart soapPart = soapMessage.getSOAPPart();

        String serverURI = " ";

        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);

        serverURI = "http://ericsson.com/services/ws_CIL_4/sessionchange";

        envelope.addNamespaceDeclaration("ses",serverURI);

        SOAPBody soapBody = envelope.getBody();
        soapBody.addDocument(document);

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
