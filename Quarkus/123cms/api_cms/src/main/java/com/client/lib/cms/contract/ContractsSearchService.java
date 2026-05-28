package com.client.lib.cms.contract;

import com.client.lib.ericsson.ws_cil_5.contractssearch.*;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import java.math.BigInteger;
import java.util.List;

/**
 * Created by osadmin on 9/7/15.
 */
public final class ContractsSearchService {
    public final static SOAPMessage createSOAPRequest(String csIdPub,String msisdn,String stmedno,Long csId,Long coStatus,Long srchCount,String dirnum,String searcher, String adrEmail, String cmsUser, String cmsPassword) throws Exception {
        ContractsSearchRequest contractsSearchRequest = new ContractsSearchRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(msisdn != null) inputAttributes.setDirnum(msisdn);
        else if(stmedno != null) inputAttributes.setSmNum(stmedno);
        if(csId != null) inputAttributes.setCsId(csId);
        if(coStatus != null) inputAttributes.setCoStatus(BigInteger.valueOf(coStatus));
        if(srchCount != null) inputAttributes.setSrchCount(srchCount);
        if(dirnum != null) inputAttributes.setDirnum(dirnum);
        if(searcher != null) inputAttributes.setSearcher(searcher);
        if(csIdPub != null) inputAttributes.setCsIdPub(csIdPub);
        if(adrEmail != null) inputAttributes.setAdrEmail(adrEmail.trim());

        contractsSearchRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        contractsSearchRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(contractsSearchRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CIL_5/contractssearch";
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