
package com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread package. 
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

    private final static QName _FinancialDocumentDetailReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/financialdocumentdetailread", "financialDocumentDetailReadRequest");
    private final static QName _FinancialDocumentDetailReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/financialdocumentdetailread", "financialDocumentDetailReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FinancialDocumentDetailReadRequest }
     * 
     */
    public FinancialDocumentDetailReadRequest createFinancialDocumentDetailReadRequest() {
        return new FinancialDocumentDetailReadRequest();
    }

    /**
     * Create an instance of {@link FinancialDocumentDetailReadResponse }
     * 
     */
    public FinancialDocumentDetailReadResponse createFinancialDocumentDetailReadResponse() {
        return new FinancialDocumentDetailReadResponse();
    }

    /**
     * Create an instance of {@link ItemsListpartResponse }
     * 
     */
    public ItemsListpartResponse createItemsListpartResponse() {
        return new ItemsListpartResponse();
    }

    /**
     * Create an instance of {@link ItemsResponse }
     * 
     */
    public ItemsResponse createItemsResponse() {
        return new ItemsResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialDocumentDetailReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/financialdocumentdetailread", name = "financialDocumentDetailReadRequest")
    public JAXBElement<FinancialDocumentDetailReadRequest> createFinancialDocumentDetailReadRequest(FinancialDocumentDetailReadRequest value) {
        return new JAXBElement<FinancialDocumentDetailReadRequest>(_FinancialDocumentDetailReadRequest_QNAME, FinancialDocumentDetailReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialDocumentDetailReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/financialdocumentdetailread", name = "financialDocumentDetailReadResponse")
    public JAXBElement<FinancialDocumentDetailReadResponse> createFinancialDocumentDetailReadResponse(FinancialDocumentDetailReadResponse value) {
        return new JAXBElement<FinancialDocumentDetailReadResponse>(_FinancialDocumentDetailReadResponse_QNAME, FinancialDocumentDetailReadResponse.class, null, value);
    }

}
