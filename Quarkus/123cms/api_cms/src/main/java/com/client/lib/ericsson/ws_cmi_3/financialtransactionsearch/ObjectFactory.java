
package com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch package.
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _FinancialTransactionSearchRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_3/financialtransactionsearch", "financialTransactionSearchRequest");
    private final static QName _FinancialTransactionSearchResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_3/financialtransactionsearch", "financialTransactionSearchResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FinancialTransactionSearchRequest }
     * 
     */
    public FinancialTransactionSearchRequest createFinancialTransactionSearchRequest() {
        return new FinancialTransactionSearchRequest();
    }

    /**
     * Create an instance of {@link FinancialTransactionSearchResponse }
     * 
     */
    public FinancialTransactionSearchResponse createFinancialTransactionSearchResponse() {
        return new FinancialTransactionSearchResponse();
    }

    /**
     * Create an instance of {@link TransactionsListpartResponse }
     * 
     */
    public TransactionsListpartResponse createTransactionsListpartResponse() {
        return new TransactionsListpartResponse();
    }

    /**
     * Create an instance of {@link TransactionsResponse }
     * 
     */
    public TransactionsResponse createTransactionsResponse() {
        return new TransactionsResponse();
    }

    /**
     * Create an instance of {@link TransCodesRequest }
     * 
     */
    public TransCodesRequest createTransCodesRequest() {
        return new TransCodesRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialTransactionSearchRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_3/financialtransactionsearch", name = "financialTransactionSearchRequest")
    public JAXBElement<FinancialTransactionSearchRequest> createFinancialTransactionSearchRequest(FinancialTransactionSearchRequest value) {
        return new JAXBElement<FinancialTransactionSearchRequest>(_FinancialTransactionSearchRequest_QNAME, FinancialTransactionSearchRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialTransactionSearchResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_3/financialtransactionsearch", name = "financialTransactionSearchResponse")
    public JAXBElement<FinancialTransactionSearchResponse> createFinancialTransactionSearchResponse(FinancialTransactionSearchResponse value) {
        return new JAXBElement<FinancialTransactionSearchResponse>(_FinancialTransactionSearchResponse_QNAME, FinancialTransactionSearchResponse.class, null, value);
    }

}
