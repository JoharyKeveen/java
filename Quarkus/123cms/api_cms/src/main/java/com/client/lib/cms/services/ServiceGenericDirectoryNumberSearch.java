package com.client.lib.cms.services;

import api.cms.helper.Helper;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.*;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.apache.logging.log4j.core.tools.picocli.CommandLine;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.*;
import java.math.BigInteger;

public class ServiceGenericDirectoryNumberSearch {
    public final static SOAPMessage createSOAPRequest(String dirnum, Long plcode, Long npcode, Long submId, String npcodePub,
                                                      String plcodePub, String submIdPub, Long hlcode, String hlcodePub, Long hmcode, String hmcodePub, Long vpnId, String vpnIdPub, String prefix,
                                                      String publicDnNum, Long publicNpcode, String publicNpcodePub, Long sncode, String sncodePub, Boolean requiredMappingRule, Boolean searchBlock,
                                                      BigInteger minBlkSize, BigInteger maxBlkSize, ParameterValuesRequest parameterValues, DntypesRequest dntypes, StatusesRequest statuses,
                                                      BigInteger searchCount, Boolean reservation, Long csId, String csIdPub, Long rscode, String rscodePub, String cmsUser, String cmsPassword) throws ParserConfigurationException, JAXBException, SOAPException {
        GenericDirectoryNumberSearchRequest genericDirectoryNumberSearchRequest = new GenericDirectoryNumberSearchRequest();
        InputAttributes inputAttributes = new InputAttributes();

        if(npcode != null) inputAttributes.setNpcode(npcode);
        if(npcodePub != null) inputAttributes.setNpcodePub(npcodePub);
        if(plcode != null) inputAttributes.setPlcode(plcode);
        if(plcodePub != null) inputAttributes.setPlcodePub(plcodePub);
        if(submIdPub != null) inputAttributes.setSubmIdPub(submIdPub);
        if(hlcode != null) inputAttributes.setHlcode(hlcode);
        if(hlcodePub != null) inputAttributes.setHlcodePub(hlcodePub);
        if(hmcode != null) inputAttributes.setHmcode(hmcode);
        if(hmcodePub != null) inputAttributes.setHmcodePub(hmcodePub);
        if(vpnId != null) inputAttributes.setVpnId(vpnId);
        if(vpnIdPub != null) inputAttributes.setVpnIdPub(vpnIdPub);
        if(prefix != null) inputAttributes.setPrefix(prefix);
        if(publicDnNum != null) inputAttributes.setPublicDnNum(publicDnNum);
        if(publicNpcode != null) inputAttributes.setPublicNpcode(publicNpcode);
        if(publicNpcodePub != null) inputAttributes.setPublicNpcodePub(publicNpcodePub);
        if(sncodePub != null) inputAttributes.setSncodePub(sncodePub);
        if(requiredMappingRule != null) inputAttributes.setRequiredMappingRule(requiredMappingRule);
        if(searchBlock != null) inputAttributes.setSearchBlock(searchBlock);
        if(minBlkSize != null) inputAttributes.setMinBlkSize(minBlkSize);
        if(maxBlkSize != null) inputAttributes.setMaxBlkSize(maxBlkSize);
        if(reservation != null) inputAttributes.setReservation(reservation);
        if(parameterValues != null) inputAttributes.setParameterValues(parameterValues);
        if(dntypes != null) inputAttributes.setDntypes(dntypes);
        if(statuses != null) inputAttributes.setStatuses(statuses);
        if(dirnum != null) inputAttributes.setDirnum(dirnum);
        if(submId != null) inputAttributes.setSubmId(submId);
        if(searchCount != null) inputAttributes.setSearchCount(searchCount);
        if(csId != null) inputAttributes.setCsId(csId);
        if(csIdPub != null) inputAttributes.setCsIdPub(csIdPub);
        if(rscode != null) inputAttributes.setRscode(rscode);
        if(rscodePub != null) inputAttributes.setRscodePub(rscodePub);
        if(sncode != null) inputAttributes.setSncode(sncode);

        genericDirectoryNumberSearchRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();

        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        genericDirectoryNumberSearchRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(GenericDirectoryNumberSearchRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(genericDirectoryNumberSearchRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("gen", serverURI);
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
