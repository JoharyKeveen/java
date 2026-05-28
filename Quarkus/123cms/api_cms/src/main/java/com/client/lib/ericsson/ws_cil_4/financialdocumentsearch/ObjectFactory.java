
package com.client.lib.ericsson.ws_cil_4.financialdocumentsearch;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cil_4.financialdocumentsearch package. 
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

    private final static QName _FinancialDocumentSearchResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_4/financialdocumentsearch", "financialDocumentSearchResponse");
    private final static QName _FinancialDocumentSearchRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_4/financialdocumentsearch", "financialDocumentSearchRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cil_4.financialdocumentsearch
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FinancialDocumentSearchResponse }
     * 
     */
    public FinancialDocumentSearchResponse createFinancialDocumentSearchResponse() {
        return new FinancialDocumentSearchResponse();
    }

    /**
     * Create an instance of {@link FinancialDocumentSearchRequest }
     * 
     */
    public FinancialDocumentSearchRequest createFinancialDocumentSearchRequest() {
        return new FinancialDocumentSearchRequest();
    }

    /**
     * Create an instance of {@link DocumentProcessingStatusesRequest }
     * 
     */
    public DocumentProcessingStatusesRequest createDocumentProcessingStatusesRequest() {
        return new DocumentProcessingStatusesRequest();
    }

    /**
     * Create an instance of {@link DocTypesRequest }
     * 
     */
    public DocTypesRequest createDocTypesRequest() {
        return new DocTypesRequest();
    }

    /**
     * Create an instance of {@link DocumentsResponse }
     * 
     */
    public DocumentsResponse createDocumentsResponse() {
        return new DocumentsResponse();
    }

    /**
     * Create an instance of {@link DocumentsListpartResponse }
     * 
     */
    public DocumentsListpartResponse createDocumentsListpartResponse() {
        return new DocumentsListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialDocumentSearchResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_4/financialdocumentsearch", name = "financialDocumentSearchResponse")
    public JAXBElement<FinancialDocumentSearchResponse> createFinancialDocumentSearchResponse(FinancialDocumentSearchResponse value) {
        return new JAXBElement<FinancialDocumentSearchResponse>(_FinancialDocumentSearchResponse_QNAME, FinancialDocumentSearchResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FinancialDocumentSearchRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_4/financialdocumentsearch", name = "financialDocumentSearchRequest")
    public JAXBElement<FinancialDocumentSearchRequest> createFinancialDocumentSearchRequest(FinancialDocumentSearchRequest value) {
        return new JAXBElement<FinancialDocumentSearchRequest>(_FinancialDocumentSearchRequest_QNAME, FinancialDocumentSearchRequest.class, null, value);
    }

}
