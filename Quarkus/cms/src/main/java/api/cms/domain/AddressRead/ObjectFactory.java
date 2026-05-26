
package api.cms.domain.AddressRead;

import api.cms.domain.*;
import api.cms.domain.AddressRead.AddressReadRequest;
import api.cms.domain.AddressRead.AddressReadResponse;
import api.cms.domain.AddressRead.InputAttributes;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the api.cms.generated.AddressRead package. 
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

    private final static QName _AddressReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/addressread", "addressReadRequest");
    private final static QName _AddressReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/addressread", "addressReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: api.cms.generated.AddressRead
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
     * Create an instance of {@link AddressReadRequest }
     * 
     */
    public AddressReadRequest createAddressReadRequest() {
        return new AddressReadRequest();
    }

    /**
     * Create an instance of {@link AddressReadResponse }
     * 
     */
    public AddressReadResponse createAddressReadResponse() {
        return new AddressReadResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddressReadRequest }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AddressReadRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/addressread", name = "addressReadRequest")
    public JAXBElement<AddressReadRequest> createAddressReadRequest(AddressReadRequest value) {
        return new JAXBElement<AddressReadRequest>(_AddressReadRequest_QNAME, AddressReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddressReadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AddressReadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/addressread", name = "addressReadResponse")
    public JAXBElement<AddressReadResponse> createAddressReadResponse(AddressReadResponse value) {
        return new JAXBElement<AddressReadResponse>(_AddressReadResponse_QNAME, AddressReadResponse.class, null, value);
    }

}
