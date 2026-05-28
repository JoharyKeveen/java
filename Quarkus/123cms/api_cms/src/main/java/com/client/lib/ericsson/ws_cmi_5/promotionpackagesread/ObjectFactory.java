
package com.client.lib.ericsson.ws_cmi_5.promotionpackagesread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.promotionpackagesread package. 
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

    private final static QName _PromotionPackagesReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/promotionpackagesread", "promotionPackagesReadResponse");
    private final static QName _PromotionPackagesReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/promotionpackagesread", "promotionPackagesReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.promotionpackagesread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link PromotionPackagesReadResponse }
     * 
     */
    public PromotionPackagesReadResponse createPromotionPackagesReadResponse() {
        return new PromotionPackagesReadResponse();
    }

    /**
     * Create an instance of {@link PromotionPackagesReadRequest }
     * 
     */
    public PromotionPackagesReadRequest createPromotionPackagesReadRequest() {
        return new PromotionPackagesReadRequest();
    }

    /**
     * Create an instance of {@link PromotionPackagesResponse }
     * 
     */
    public PromotionPackagesResponse createPromotionPackagesResponse() {
        return new PromotionPackagesResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link PromotionPackagesListpartResponse }
     * 
     */
    public PromotionPackagesListpartResponse createPromotionPackagesListpartResponse() {
        return new PromotionPackagesListpartResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PromotionPackagesReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/promotionpackagesread", name = "promotionPackagesReadResponse")
    public JAXBElement<PromotionPackagesReadResponse> createPromotionPackagesReadResponse(PromotionPackagesReadResponse value) {
        return new JAXBElement<PromotionPackagesReadResponse>(_PromotionPackagesReadResponse_QNAME, PromotionPackagesReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PromotionPackagesReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/promotionpackagesread", name = "promotionPackagesReadRequest")
    public JAXBElement<PromotionPackagesReadRequest> createPromotionPackagesReadRequest(PromotionPackagesReadRequest value) {
        return new JAXBElement<PromotionPackagesReadRequest>(_PromotionPackagesReadRequest_QNAME, PromotionPackagesReadRequest.class, null, value);
    }

}
