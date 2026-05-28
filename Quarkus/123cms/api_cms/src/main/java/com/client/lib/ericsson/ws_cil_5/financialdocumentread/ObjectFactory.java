
package com.client.lib.ericsson.ws_cil_5.financialdocumentread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.financialdocumentread package.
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

    private final static QName _FinancialDocumentReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/financialdocumentread", "financialDocumentReadRequest");
    private final static QName _FinancialDocumentReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/financialdocumentread", "financialDocumentReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.financialdocumentread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FinancialDocumentReadResponse }
     * 
     */
    public FinancialDocumentReadResponse createFinancialDocumentReadResponse() {
        return new FinancialDocumentReadResponse();
    }

    /**
     * Create an instance of {@link FinancialDocumentReadRequest }
     * 
     */
    public FinancialDocumentReadRequest createFinancialDocumentReadRequest() {
        return new FinancialDocumentReadRequest();
    }

    /**
     * Create an instance of {@link DocItemsResponse }
     * 
     */
    public DocItemsResponse createDocItemsResponse() {
        return new DocItemsResponse();
    }

    /**
     * Create an instance of {@link DocumentProcessingStatusHistoryListpartResponse }
     * 
     */
    public DocumentProcessingStatusHistoryListpartResponse createDocumentProcessingStatusHistoryListpartResponse() {
        return new DocumentProcessingStatusHistoryListpartResponse();
    }

    /**
     * Create an instance of {@link DocumentProcessingStatusHistoryResponse }
     * 
     */
    public DocumentProcessingStatusHistoryResponse createDocumentProcessingStatusHistoryResponse() {
        return new DocumentProcessingStatusHistoryResponse();
    }

    /**
     * Create an instance of {@link TaxItemsListpartResponse }
     * 
     */
    public TaxItemsListpartResponse createTaxItemsListpartResponse() {
        return new TaxItemsListpartResponse();
    }

    /**
     * Create an instance of {@link TaxItemsResponse }
     * 
     */
    public TaxItemsResponse createTaxItemsResponse() {
        return new TaxItemsResponse();
    }

    /**
     * Create an instance of {@link DocItemsListpartResponse }
     * 
     */
    public DocItemsListpartResponse createDocItemsListpartResponse() {
        return new DocItemsListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialDocumentReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/financialdocumentread", name = "financialDocumentReadRequest")
    public JAXBElement<FinancialDocumentReadRequest> createFinancialDocumentReadRequest(FinancialDocumentReadRequest value) {
        return new JAXBElement<FinancialDocumentReadRequest>(_FinancialDocumentReadRequest_QNAME, FinancialDocumentReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialDocumentReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/financialdocumentread", name = "financialDocumentReadResponse")
    public JAXBElement<FinancialDocumentReadResponse> createFinancialDocumentReadResponse(FinancialDocumentReadResponse value) {
        return new JAXBElement<FinancialDocumentReadResponse>(_FinancialDocumentReadResponse_QNAME, FinancialDocumentReadResponse.class, null, value);
    }

}
