package com.client.lib.cms.services;


import com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch.FinancialTransactionSearchRequest;
import com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch.InputAttributes;
import com.client.lib.ericsson.ws_cmi_3.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cmi_3.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cmi_3.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import java.util.Date;
import java.util.GregorianCalendar;

public class ServiceFinancialTransactionSearch {
    public final static SOAPMessage createSOAPRequest(String transactionRefnum, Date entryDateFrom, Date entryDateUntil, String cmsUser, String cmsPassword) throws Exception {
        FinancialTransactionSearchRequest financialTransactionSearchRequest = new FinancialTransactionSearchRequest();
        InputAttributes inputAttributes = new InputAttributes();
        inputAttributes.setTransactionRefnum(transactionRefnum);
        inputAttributes.setEntryDateFrom(getXMLGregorianCalendarFromDate(entryDateFrom));
        inputAttributes.setEntryDateUntil(getXMLGregorianCalendarFromDate(entryDateUntil));
        financialTransactionSearchRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        financialTransactionSearchRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(FinancialTransactionSearchRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(financialTransactionSearchRequest, document);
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

    public final static XMLGregorianCalendar getXMLGregorianCalendarFromDate(Date date) throws DatatypeConfigurationException {
        if(date != null){
            GregorianCalendar c = new GregorianCalendar();
            c.setTime(date);
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
        }
        return null;
    }
}
