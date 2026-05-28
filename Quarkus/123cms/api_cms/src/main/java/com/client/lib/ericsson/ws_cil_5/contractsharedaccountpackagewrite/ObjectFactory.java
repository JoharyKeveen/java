
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackagewrite;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackagewrite package.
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

    private final static QName _ContractSharedAccountPackageWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", "contractSharedAccountPackageWriteRequest");
    private final static QName _InputAttributesContractAssignmentDTO_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", "contractAssignmentDTO");
    private final static QName _InputAttributesReferenceDTO_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", "referenceDTO");
    private final static QName _InputAttributesAction_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", "action");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackagewrite
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractSharedAccountPackageWriteRequest }
     * 
     */
    public ContractSharedAccountPackageWriteRequest createContractSharedAccountPackageWriteRequest() {
        return new ContractSharedAccountPackageWriteRequest();
    }

    /**
     * Create an instance of {@link ContractAssignmentDTO }
     * 
     */
    public ContractAssignmentDTO createContractAssignmentDTO() {
        return new ContractAssignmentDTO();
    }

    /**
     * Create an instance of {@link DetailsRequest }
     * 
     */
    public DetailsRequest createDetailsRequest() {
        return new DetailsRequest();
    }

    /**
     * Create an instance of {@link SharedAccountPackageAssignmentDetailDTO }
     * 
     */
    public SharedAccountPackageAssignmentDetailDTO createSharedAccountPackageAssignmentDetailDTO() {
        return new SharedAccountPackageAssignmentDetailDTO();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link ReferenceDTO }
     * 
     */
    public ReferenceDTO createReferenceDTO() {
        return new ReferenceDTO();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractSharedAccountPackageWriteRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", name = "contractSharedAccountPackageWriteRequest")
    public JAXBElement<ContractSharedAccountPackageWriteRequest> createContractSharedAccountPackageWriteRequest(ContractSharedAccountPackageWriteRequest value) {
        return new JAXBElement<ContractSharedAccountPackageWriteRequest>(_ContractSharedAccountPackageWriteRequest_QNAME, ContractSharedAccountPackageWriteRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractAssignmentDTO }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", name = "contractAssignmentDTO", scope = InputAttributes.class)
    public JAXBElement<ContractAssignmentDTO> createInputAttributesContractAssignmentDTO(ContractAssignmentDTO value) {
        return new JAXBElement<ContractAssignmentDTO>(_InputAttributesContractAssignmentDTO_QNAME, ContractAssignmentDTO.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ReferenceDTO }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", name = "referenceDTO", scope = InputAttributes.class)
    public JAXBElement<ReferenceDTO> createInputAttributesReferenceDTO(ReferenceDTO value) {
        return new JAXBElement<ReferenceDTO>(_InputAttributesReferenceDTO_QNAME, ReferenceDTO.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite", name = "action", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesAction(String value) {
        return new JAXBElement<String>(_InputAttributesAction_QNAME, String.class, InputAttributes.class, value);
    }

}
