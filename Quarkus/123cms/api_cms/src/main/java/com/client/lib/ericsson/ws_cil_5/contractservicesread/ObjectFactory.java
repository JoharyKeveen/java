//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.30 � 02:01:02 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractservicesread;

import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import com.client.lib.lhsws.money.Money;
import com.client.lib.lhsws.svlany.Svlany;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.contractservicesread package.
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

    private final static QName _ContractServicesReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractservicesread", "contractServicesReadRequest");
    private final static QName _ContractServicesReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractservicesread", "contractServicesReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractservicesread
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
     * Create an instance of {@link ContractServicesReadResponse }
     * 
     */
    public ContractServicesReadResponse createContractServicesReadResponse() {
        return new ContractServicesReadResponse();
    }

    /**
     * Create an instance of {@link ContractServicesReadRequest }
     * 
     */
    public ContractServicesReadRequest createContractServicesReadRequest() {
        return new ContractServicesReadRequest();
    }

    /**
     * Create an instance of {@link BsgConfigurationResponse }
     * 
     */
    public BsgConfigurationResponse createBsgConfigurationResponse() {
        return new BsgConfigurationResponse();
    }

    /**
     * Create an instance of {@link DirectoryNumbersResponse }
     * 
     */
    public DirectoryNumbersResponse createDirectoryNumbersResponse() {
        return new DirectoryNumbersResponse();
    }

    /**
     * Create an instance of {@link CugMembershipsListpartResponse }
     * 
     */
    public CugMembershipsListpartResponse createCugMembershipsListpartResponse() {
        return new CugMembershipsListpartResponse();
    }

    /**
     * Create an instance of {@link BasicservicegroupassigmentsListpartResponse }
     * 
     */
    public BasicservicegroupassigmentsListpartResponse createBasicservicegroupassigmentsListpartResponse() {
        return new BasicservicegroupassigmentsListpartResponse();
    }

    /**
     * Create an instance of {@link DirectoryNumbersListpartResponse }
     * 
     */
    public DirectoryNumbersListpartResponse createDirectoryNumbersListpartResponse() {
        return new DirectoryNumbersListpartResponse();
    }

    /**
     * Create an instance of {@link CugMembershipsResponse }
     * 
     */
    public CugMembershipsResponse createCugMembershipsResponse() {
        return new CugMembershipsResponse();
    }

    /**
     * Create an instance of {@link ServicesResponse }
     * 
     */
    public ServicesResponse createServicesResponse() {
        return new ServicesResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link BsgConfigurationListpartResponse }
     * 
     */
    public BsgConfigurationListpartResponse createBsgConfigurationListpartResponse() {
        return new BsgConfigurationListpartResponse();
    }

    /**
     * Create an instance of {@link PortsListpartResponse }
     * 
     */
    public PortsListpartResponse createPortsListpartResponse() {
        return new PortsListpartResponse();
    }

    /**
     * Create an instance of {@link BasicservicegroupassigmentsResponse }
     * 
     */
    public BasicservicegroupassigmentsResponse createBasicservicegroupassigmentsResponse() {
        return new BasicservicegroupassigmentsResponse();
    }

    /**
     * Create an instance of {@link PortsResponse }
     * 
     */
    public PortsResponse createPortsResponse() {
        return new PortsResponse();
    }

    /**
     * Create an instance of {@link ServicesListpartResponse }
     * 
     */
    public ServicesListpartResponse createServicesListpartResponse() {
        return new ServicesListpartResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServicesReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractservicesread", name = "contractServicesReadRequest")
    public JAXBElement<ContractServicesReadRequest> createContractServicesReadRequest(ContractServicesReadRequest value) {
        return new JAXBElement<ContractServicesReadRequest>(_ContractServicesReadRequest_QNAME, ContractServicesReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServicesReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractservicesread", name = "contractServicesReadResponse")
    public JAXBElement<ContractServicesReadResponse> createContractServicesReadResponse(ContractServicesReadResponse value) {
        return new JAXBElement<ContractServicesReadResponse>(_ContractServicesReadResponse_QNAME, ContractServicesReadResponse.class, null, value);
    }

}
