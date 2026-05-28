
package com.client.lib.ericsson.ws_cil_4.financialtransactionwrite;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_4.financialtransactionwrite package.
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

    private final static QName _FinancialTransactionWriteResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_4/financialtransactionwrite", "financialTransactionWriteResponse");
    private final static QName _FinancialTransactionWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_4/financialtransactionwrite", "financialTransactionWriteRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_4.financialtransactionwrite
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FinancialTransactionWriteRequest }
     * 
     */
    public FinancialTransactionWriteRequest createFinancialTransactionWriteRequest() {
        return new FinancialTransactionWriteRequest();
    }

    /**
     * Create an instance of {@link FinancialTransactionWriteResponse }
     * 
     */
    public FinancialTransactionWriteResponse createFinancialTransactionWriteResponse() {
        return new FinancialTransactionWriteResponse();
    }

    /**
     * Create an instance of {@link TransItemsListpartRequest }
     * 
     */
    public TransItemsListpartRequest createTransItemsListpartRequest() {
        return new TransItemsListpartRequest();
    }

    /**
     * Create an instance of {@link ResultListResponse }
     * 
     */
    public ResultListResponse createResultListResponse() {
        return new ResultListResponse();
    }

    /**
     * Create an instance of {@link DetailsRequest }
     * 
     */
    public DetailsRequest createDetailsRequest() {
        return new DetailsRequest();
    }

    /**
     * Create an instance of {@link TransItemsRequest }
     * 
     */
    public TransItemsRequest createTransItemsRequest() {
        return new TransItemsRequest();
    }

    /**
     * Create an instance of {@link ResultListListpartResponse }
     * 
     */
    public ResultListListpartResponse createResultListListpartResponse() {
        return new ResultListListpartResponse();
    }

    /**
     * Create an instance of {@link DetailsListpartRequest }
     * 
     */
    public DetailsListpartRequest createDetailsListpartRequest() {
        return new DetailsListpartRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialTransactionWriteResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_4/financialtransactionwrite", name = "financialTransactionWriteResponse")
    public JAXBElement<FinancialTransactionWriteResponse> createFinancialTransactionWriteResponse(FinancialTransactionWriteResponse value) {
        return new JAXBElement<FinancialTransactionWriteResponse>(_FinancialTransactionWriteResponse_QNAME, FinancialTransactionWriteResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialTransactionWriteRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_4/financialtransactionwrite", name = "financialTransactionWriteRequest")
    public JAXBElement<FinancialTransactionWriteRequest> createFinancialTransactionWriteRequest(FinancialTransactionWriteRequest value) {
        return new JAXBElement<FinancialTransactionWriteRequest>(_FinancialTransactionWriteRequest_QNAME, FinancialTransactionWriteRequest.class, null, value);
    }

}
