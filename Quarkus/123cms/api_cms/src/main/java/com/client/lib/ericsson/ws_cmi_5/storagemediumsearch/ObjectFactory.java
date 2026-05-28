
package com.client.lib.ericsson.ws_cmi_5.storagemediumsearch;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cmi_5.storagemediumsearch package.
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

    private final static QName _StorageMediumSearchRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/storagemediumsearch", "storageMediumSearchRequest");
    private final static QName _StorageMediumSearchResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/storagemediumsearch", "storageMediumSearchResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cmi_5.storagemediumsearch
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link StorageMediumSearchRequest }
     * 
     */
    public StorageMediumSearchRequest createStorageMediumSearchRequest() {
        return new StorageMediumSearchRequest();
    }

    /**
     * Create an instance of {@link StorageMediumSearchResponse }
     * 
     */
    public StorageMediumSearchResponse createStorageMediumSearchResponse() {
        return new StorageMediumSearchResponse();
    }

    /**
     * Create an instance of {@link AllStoragemediumsResponse }
     * 
     */
    public AllStoragemediumsResponse createAllStoragemediumsResponse() {
        return new AllStoragemediumsResponse();
    }

    /**
     * Create an instance of {@link AllStoragemediumsListpartResponse }
     * 
     */
    public AllStoragemediumsListpartResponse createAllStoragemediumsListpartResponse() {
        return new AllStoragemediumsListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link StorageMediumSearchRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/storagemediumsearch", name = "storageMediumSearchRequest")
    public JAXBElement<StorageMediumSearchRequest> createStorageMediumSearchRequest(StorageMediumSearchRequest value) {
        return new JAXBElement<StorageMediumSearchRequest>(_StorageMediumSearchRequest_QNAME, StorageMediumSearchRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link StorageMediumSearchResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/storagemediumsearch", name = "storageMediumSearchResponse")
    public JAXBElement<StorageMediumSearchResponse> createStorageMediumSearchResponse(StorageMediumSearchResponse value) {
        return new JAXBElement<StorageMediumSearchResponse>(_StorageMediumSearchResponse_QNAME, StorageMediumSearchResponse.class, null, value);
    }

}
