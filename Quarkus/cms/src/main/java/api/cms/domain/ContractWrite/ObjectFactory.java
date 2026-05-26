
package api.cms.domain.ContractWrite;

import api.cms.domain.*;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the api.cms.generated.ContractWriteService package. 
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

    private final static QName _ContractWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractwrite", "contractWriteRequest");
    private final static QName _ContractWriteResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractwrite", "contractWriteResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: api.cms.generated.ContractWriteService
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
     * Create an instance of {@link ContractWriteRequest }
     * 
     */
    public ContractWriteRequest createContractWriteRequest() {
        return new ContractWriteRequest();
    }

    /**
     * Create an instance of {@link ContractWriteResponse }
     * 
     */
    public ContractWriteResponse createContractWriteResponse() {
        return new ContractWriteResponse();
    }

    /**
     * Create an instance of {@link AutoassignedservicesListpartResponse }
     * 
     */
    public AutoassignedservicesListpartResponse createAutoassignedservicesListpartResponse() {
        return new AutoassignedservicesListpartResponse();
    }

    /**
     * Create an instance of {@link AutoassignedservicesResponse }
     * 
     */
    public AutoassignedservicesResponse createAutoassignedservicesResponse() {
        return new AutoassignedservicesResponse();
    }

    /**
     * Create an instance of {@link CoDevRetentionsListpartRequest }
     * 
     */
    public CoDevRetentionsListpartRequest createCoDevRetentionsListpartRequest() {
        return new CoDevRetentionsListpartRequest();
    }

    /**
     * Create an instance of {@link CoDevRetentionsRequest }
     * 
     */
    public CoDevRetentionsRequest createCoDevRetentionsRequest() {
        return new CoDevRetentionsRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractWriteRequest }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ContractWriteRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractwrite", name = "contractWriteRequest")
    public JAXBElement<ContractWriteRequest> createContractWriteRequest(ContractWriteRequest value) {
        return new JAXBElement<ContractWriteRequest>(_ContractWriteRequest_QNAME, ContractWriteRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractWriteResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ContractWriteResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractwrite", name = "contractWriteResponse")
    public JAXBElement<ContractWriteResponse> createContractWriteResponse(ContractWriteResponse value) {
        return new JAXBElement<ContractWriteResponse>(_ContractWriteResponse_QNAME, ContractWriteResponse.class, null, value);
    }

}
