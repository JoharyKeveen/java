
package api.cms.domain.AddressWrite;

import api.cms.domain.*;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the api.cms.generated.AddressWrite package. 
 * &lt;p&gt;An ObjectFactory allows you to programatically 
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

    private final static QName _AddressWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/addresswrite", "addressWriteRequest");
    private final static QName _AddressWriteResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/addresswrite", "addressWriteResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: api.cms.generated.AddressWrite
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Money }
     * 
     */
    public Money createMoney() {
        return new Money();
    }

    /**
     * Create an instance of {@link Svlany }
     * 
     */
    public Svlany createSvlany() {
        return new Svlany();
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
     * Create an instance of {@link AddressWriteRequest }
     * 
     */
    public AddressWriteRequest createAddressWriteRequest() {
        return new AddressWriteRequest();
    }

    /**
     * Create an instance of {@link AddressWriteResponse }
     * 
     */
    public AddressWriteResponse createAddressWriteResponse() {
        return new AddressWriteResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddressWriteRequest }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AddressWriteRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/addresswrite", name = "addressWriteRequest")
    public JAXBElement<AddressWriteRequest> createAddressWriteRequest(AddressWriteRequest value) {
        return new JAXBElement<AddressWriteRequest>(_AddressWriteRequest_QNAME, AddressWriteRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddressWriteResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AddressWriteResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/addresswrite", name = "addressWriteResponse")
    public JAXBElement<AddressWriteResponse> createAddressWriteResponse(AddressWriteResponse value) {
        return new JAXBElement<AddressWriteResponse>(_AddressWriteResponse_QNAME, AddressWriteResponse.class, null, value);
    }

}
