//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 02:26:20 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceswrite;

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
 * generated in the com.client.lib.ericsson.ws_cil_5.contractserviceswrite package.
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

    private final static QName _ContractServicesWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractserviceswrite", "contractServicesWriteRequest");
    private final static QName _ContractServicesWriteResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractserviceswrite", "contractServicesWriteResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractserviceswrite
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
     * Create an instance of {@link ContractServicesWriteResponse }
     * 
     */
    public ContractServicesWriteResponse createContractServicesWriteResponse() {
        return new ContractServicesWriteResponse();
    }

    /**
     * Create an instance of {@link ContractServicesWriteRequest }
     * 
     */
    public ContractServicesWriteRequest createContractServicesWriteRequest() {
        return new ContractServicesWriteRequest();
    }

    /**
     * Create an instance of {@link AutochangedservicesListpartResponse }
     * 
     */
    public AutochangedservicesListpartResponse createAutochangedservicesListpartResponse() {
        return new AutochangedservicesListpartResponse();
    }

    /**
     * Create an instance of {@link BsgConfigurationRequest }
     * 
     */
    public BsgConfigurationRequest createBsgConfigurationRequest() {
        return new BsgConfigurationRequest();
    }

    /**
     * Create an instance of {@link BsgConfigurationListpartRequest }
     * 
     */
    public BsgConfigurationListpartRequest createBsgConfigurationListpartRequest() {
        return new BsgConfigurationListpartRequest();
    }

    /**
     * Create an instance of {@link AutochangedservicesResponse }
     * 
     */
    public AutochangedservicesResponse createAutochangedservicesResponse() {
        return new AutochangedservicesResponse();
    }

    /**
     * Create an instance of {@link CugMembershipsListpartRequest }
     * 
     */
    public CugMembershipsListpartRequest createCugMembershipsListpartRequest() {
        return new CugMembershipsListpartRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link BasicservicegroupassigmentsListpartRequest }
     * 
     */
    public BasicservicegroupassigmentsListpartRequest createBasicservicegroupassigmentsListpartRequest() {
        return new BasicservicegroupassigmentsListpartRequest();
    }

    /**
     * Create an instance of {@link ServicesListpartRequest }
     * 
     */
    public ServicesListpartRequest createServicesListpartRequest() {
        return new ServicesListpartRequest();
    }

    /**
     * Create an instance of {@link BasicservicegroupassigmentsRequest }
     * 
     */
    public BasicservicegroupassigmentsRequest createBasicservicegroupassigmentsRequest() {
        return new BasicservicegroupassigmentsRequest();
    }

    /**
     * Create an instance of {@link CugMembershipsRequest }
     * 
     */
    public CugMembershipsRequest createCugMembershipsRequest() {
        return new CugMembershipsRequest();
    }

    /**
     * Create an instance of {@link ServicesRequest }
     * 
     */
    public ServicesRequest createServicesRequest() {
        return new ServicesRequest();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServicesWriteRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractserviceswrite", name = "contractServicesWriteRequest")
    public JAXBElement<ContractServicesWriteRequest> createContractServicesWriteRequest(ContractServicesWriteRequest value) {
        return new JAXBElement<ContractServicesWriteRequest>(_ContractServicesWriteRequest_QNAME, ContractServicesWriteRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServicesWriteResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractserviceswrite", name = "contractServicesWriteResponse")
    public JAXBElement<ContractServicesWriteResponse> createContractServicesWriteResponse(ContractServicesWriteResponse value) {
        return new JAXBElement<ContractServicesWriteResponse>(_ContractServicesWriteResponse_QNAME, ContractServicesWriteResponse.class, null, value);
    }

}
