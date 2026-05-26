
package api.cms.domain.ContractRead;

import api.cms.domain.*;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the api.cms.generated package. 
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

    private final static QName _ContractReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractread", "contractReadRequest");
    private final static QName _ContractReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractread", "contractReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: api.cms.generated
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
     * Create an instance of {@link ContractReadRequest }
     * 
     */
    public ContractReadRequest createContractReadRequest() {
        return new ContractReadRequest();
    }

    /**
     * Create an instance of {@link ContractReadResponse }
     * 
     */
    public ContractReadResponse createContractReadResponse() {
        return new ContractReadResponse();
    }

    /**
     * Create an instance of {@link ServicesListpartResponse }
     * 
     */
    public ServicesListpartResponse createServicesListpartResponse() {
        return new ServicesListpartResponse();
    }

    /**
     * Create an instance of {@link ServicesResponse }
     * 
     */
    public ServicesResponse createServicesResponse() {
        return new ServicesResponse();
    }

    /**
     * Create an instance of {@link RelatedContractsListpartResponse }
     * 
     */
    public RelatedContractsListpartResponse createRelatedContractsListpartResponse() {
        return new RelatedContractsListpartResponse();
    }

    /**
     * Create an instance of {@link RelatedContractsResponse }
     * 
     */
    public RelatedContractsResponse createRelatedContractsResponse() {
        return new RelatedContractsResponse();
    }

    /**
     * Create an instance of {@link StorageMediumsListpartResponse }
     * 
     */
    public StorageMediumsListpartResponse createStorageMediumsListpartResponse() {
        return new StorageMediumsListpartResponse();
    }

    /**
     * Create an instance of {@link StorageMediumsResponse }
     * 
     */
    public StorageMediumsResponse createStorageMediumsResponse() {
        return new StorageMediumsResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractReadRequest }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ContractReadRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractread", name = "contractReadRequest")
    public JAXBElement<ContractReadRequest> createContractReadRequest(ContractReadRequest value) {
        return new JAXBElement<ContractReadRequest>(_ContractReadRequest_QNAME, ContractReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractReadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ContractReadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractread", name = "contractReadResponse")
    public JAXBElement<ContractReadResponse> createContractReadResponse(ContractReadResponse value) {
        return new JAXBElement<ContractReadResponse>(_ContractReadResponse_QNAME, ContractReadResponse.class, null, value);
    }

}
