
package com.client.lib.ericsson.ws_cil_5.customercreate;

import com.client.lib.ericsson.ws_cil_5.customerread.*;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.nom.pio package. 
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

    private final static QName _CustomerCreateResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/customercreate", "customerCreateResponse");
    private final static QName _CustomerCreateRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/customercreate", "customerCreateRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.nom.pio
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Svlany }
     * 
     */
    public Svlany createSvlany() {
        return new Svlany();
    }

    /**
     * Create an instance of {@link Money }
     * 
     */
    public Money createMoney() {
        return new Money();
    }

    /**
     * Create an instance of {@link CustomerCreateRequest }
     * 
     */
    public CustomerCreateRequest createCustomerCreateRequest() {
        return new CustomerCreateRequest();
    }

    /**
     * Create an instance of {@link CustomerCreateResponse }
     * 
     */
    public CustomerCreateResponse createCustomerCreateResponse() {
        return new CustomerCreateResponse();
    }

    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link ValuesListpartRequest }
     *
     */
    public ValuesListpartRequest createValuesListpartRequest() {
        return new ValuesListpartRequest();
    }

    /**
     * Create an instance of {@link ValuesRequest }
     *
     */
    public ValuesRequest createValuesRequest() {
        return new ValuesRequest();
    }

    /**
     * Create an instance of {@link SessionChangeRequest }
     * 
     */
    public SessionChangeRequest createSessionChangeRequest() {
        return new SessionChangeRequest();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomerCreateResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/customercreate", name = "customerCreateResponse")
    public JAXBElement<CustomerCreateResponse> createCustomerCreateResponse(CustomerCreateResponse value) {
        return new JAXBElement<CustomerCreateResponse>(_CustomerCreateResponse_QNAME, CustomerCreateResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CustomerCreateRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/customercreate", name = "customerCreateRequest")
    public JAXBElement<CustomerCreateRequest> createCustomerCreateRequest(CustomerCreateRequest value) {
        return new JAXBElement<CustomerCreateRequest>(_CustomerCreateRequest_QNAME, CustomerCreateRequest.class, null, value);
    }

}
