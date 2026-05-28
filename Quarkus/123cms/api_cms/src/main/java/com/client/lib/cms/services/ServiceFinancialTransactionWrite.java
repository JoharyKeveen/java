package com.client.lib.cms.services;

import com.client.lib.cms.models.ModFinancialTransactionWrite;
import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.DetailsListpartRequest;
import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.DetailsRequest;
import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.FinancialTransactionWriteRequest;

import com.client.lib.ericsson.ws_cil_4.financialtransactionwrite.InputAttributes;
import com.client.lib.ericsson.ws_cil_4.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_4.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_4.sessionchange.ValuesRequest;
import com.client.lib.lhsws.money.Money;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

public class ServiceFinancialTransactionWrite {
    private final static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMM");

    public final static SOAPMessage createSOAPRequest(ModFinancialTransactionWrite modFinancialTransactionWrite, String cmsUser, String cmsPassword) throws Exception {
        FinancialTransactionWriteRequest financialTransactionWriteRequest = new FinancialTransactionWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        XMLGregorianCalendar xmlGregorianCalendar = getXMLGregorianCalendarNow();
        inputAttributes.setTransactionRefnum(modFinancialTransactionWrite.getTransactionRefnum());
        inputAttributes.setCsId(modFinancialTransactionWrite.getCsId());
        inputAttributes.setGlAccount(modFinancialTransactionWrite.getGlAccount());
        inputAttributes.setEntryDate(xmlGregorianCalendar);
        inputAttributes.setRefDate(xmlGregorianCalendar);
        inputAttributes.setUseCaseCode(modFinancialTransactionWrite.getUseCaseCode());
        inputAttributes.setPayMethodId(modFinancialTransactionWrite.getPayMethodId());
        inputAttributes.setRemark(modFinancialTransactionWrite.getRemark());

        Money money = new Money();
        money.setAmount(modFinancialTransactionWrite.getAmountCashPay());
        money.setCurrency("MGA");
        inputAttributes.setAmountCashPay(money);
        inputAttributes.setDocGlAccount("");
        inputAttributes.setPostingPeriod(simpleDateFormat.format(new Date()));
        DetailsRequest detailsRequest = new DetailsRequest();
        DetailsListpartRequest detailsListpartRequest = new DetailsListpartRequest();
        detailsListpartRequest.setDocumentId(modFinancialTransactionWrite.getDocumentId());
        detailsListpartRequest.setAssAmountCashPay(money);
        detailsListpartRequest.setCreditDebit("D");
        detailsRequest.getItem().add(detailsListpartRequest);
        inputAttributes.setDetails(detailsRequest);
        financialTransactionWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        financialTransactionWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(FinancialTransactionWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(financialTransactionWriteRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
        serverURI = "http://ericsson.com/services/ws_CIL_4/sessionchange";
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

    public final static XMLGregorianCalendar getXMLGregorianCalendarNow() throws DatatypeConfigurationException {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        DatatypeFactory datatypeFactory = DatatypeFactory.newInstance();
        XMLGregorianCalendar now = datatypeFactory.newXMLGregorianCalendar(gregorianCalendar);
        return now;
    }
}
