
package api.cms.domain.AllowedRateplansRead;

import api.cms.domain.*;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the api.cms.generated.ws_CMI_5_AllowedRateplansReadService package. 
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

    private final static QName _AllowedRateplansReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/allowedrateplansread", "allowedRateplansReadRequest");
    private final static QName _AllowedRateplansReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/allowedrateplansread", "allowedRateplansReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: api.cms.generated.ws_CMI_5_AllowedRateplansReadService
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
     * Create an instance of {@link AllowedRateplansReadRequest }
     * 
     */
    public AllowedRateplansReadRequest createAllowedRateplansReadRequest() {
        return new AllowedRateplansReadRequest();
    }

    /**
     * Create an instance of {@link AllowedRateplansReadResponse }
     * 
     */
    public AllowedRateplansReadResponse createAllowedRateplansReadResponse() {
        return new AllowedRateplansReadResponse();
    }

    /**
     * Create an instance of {@link ServicepackagesListListpartResponse }
     * 
     */
    public ServicepackagesListListpartResponse createServicepackagesListListpartResponse() {
        return new ServicepackagesListListpartResponse();
    }

    /**
     * Create an instance of {@link ServicepackagesListResponse }
     * 
     */
    public ServicepackagesListResponse createServicepackagesListResponse() {
        return new ServicepackagesListResponse();
    }

    /**
     * Create an instance of {@link ContractedServicesListListpartResponse }
     * 
     */
    public ContractedServicesListListpartResponse createContractedServicesListListpartResponse() {
        return new ContractedServicesListListpartResponse();
    }

    /**
     * Create an instance of {@link ContractedServicesListResponse }
     * 
     */
    public ContractedServicesListResponse createContractedServicesListResponse() {
        return new ContractedServicesListResponse();
    }

    /**
     * Create an instance of {@link NumRpListpartResponse }
     * 
     */
    public NumRpListpartResponse createNumRpListpartResponse() {
        return new NumRpListpartResponse();
    }

    /**
     * Create an instance of {@link NumRpResponse }
     * 
     */
    public NumRpResponse createNumRpResponse() {
        return new NumRpResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AllowedRateplansReadRequest }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AllowedRateplansReadRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/allowedrateplansread", name = "allowedRateplansReadRequest")
    public JAXBElement<AllowedRateplansReadRequest> createAllowedRateplansReadRequest(AllowedRateplansReadRequest value) {
        return new JAXBElement<AllowedRateplansReadRequest>(_AllowedRateplansReadRequest_QNAME, AllowedRateplansReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AllowedRateplansReadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AllowedRateplansReadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/allowedrateplansread", name = "allowedRateplansReadResponse")
    public JAXBElement<AllowedRateplansReadResponse> createAllowedRateplansReadResponse(AllowedRateplansReadResponse value) {
        return new JAXBElement<AllowedRateplansReadResponse>(_AllowedRateplansReadResponse_QNAME, AllowedRateplansReadResponse.class, null, value);
    }

}
