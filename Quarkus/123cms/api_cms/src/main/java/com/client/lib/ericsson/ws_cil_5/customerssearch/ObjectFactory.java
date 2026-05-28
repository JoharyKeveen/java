//
// Ce fichier a &#xfffd;t&#xfffd; g&#xfffd;n&#xfffd;r&#xfffd; par l'impl&#xfffd;mentation de r&#xfffd;f&#xfffd;rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.07 � 09:36:06 AM EAT 
//


package com.client.lib.ericsson.ws_cil_5.customerssearch;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.customerssearch package.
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

    private final static QName _CustomersSearchResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/customerssearch", "customersSearchResponse");
    private final static QName _CustomersSearchRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/customerssearch", "customersSearchRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.customerssearch
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CustomersSearchRequest }
     * 
     */
    public CustomersSearchRequest createCustomersSearchRequest() {
        return new CustomersSearchRequest();
    }

    /**
     * Create an instance of {@link CustomersSearchResponse }
     * 
     */
    public CustomersSearchResponse createCustomersSearchResponse() {
        return new CustomersSearchResponse();
    }

    /**
     * Create an instance of {@link SearchResultListpartResponse }
     * 
     */
    public SearchResultListpartResponse createSearchResultListpartResponse() {
        return new SearchResultListpartResponse();
    }

    /**
     * Create an instance of {@link StatesRequest }
     * 
     */
    public StatesRequest createStatesRequest() {
        return new StatesRequest();
    }

    /**
     * Create an instance of {@link SearchResultResponse }
     * 
     */
    public SearchResultResponse createSearchResultResponse() {
        return new SearchResultResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomersSearchResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/customerssearch", name = "customersSearchResponse")
    public JAXBElement<CustomersSearchResponse> createCustomersSearchResponse(CustomersSearchResponse value) {
        return new JAXBElement<CustomersSearchResponse>(_CustomersSearchResponse_QNAME, CustomersSearchResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomersSearchRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/customerssearch", name = "customersSearchRequest")
    public JAXBElement<CustomersSearchRequest> createCustomersSearchRequest(CustomersSearchRequest value) {
        return new JAXBElement<CustomersSearchRequest>(_CustomersSearchRequest_QNAME, CustomersSearchRequest.class, null, value);
    }

}
