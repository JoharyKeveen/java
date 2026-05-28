

package com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite;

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
 * generated in the com.ericsson.services.ws_cil_5.contractserviceparameterswrite package.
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

    private final static QName _ContractServiceParametersWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractserviceparameterswrite", "contractServiceParametersWriteRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cil_5.contractserviceparameterswrite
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
     * Create an instance of {@link ContractServiceParametersWriteRequest }
     *
     */
    public ContractServiceParametersWriteRequest createContractServiceParametersWriteRequest() {
        return new ContractServiceParametersWriteRequest();
    }

    /**
     * Create an instance of {@link TargetParamValuesListpartRequest }
     *
     */
    public TargetParamValuesListpartRequest createTargetParamValuesListpartRequest() {
        return new TargetParamValuesListpartRequest();
    }

    /**
     * Create an instance of {@link MultValuesRequest }
     *
     */
    public MultValuesRequest createMultValuesRequest() {
        return new MultValuesRequest();
    }

    /**
     * Create an instance of {@link ParamValuesListpartRequest }
     *
     */
    public ParamValuesListpartRequest createParamValuesListpartRequest() {
        return new ParamValuesListpartRequest();
    }

    /**
     * Create an instance of {@link ParamValuesRequest }
     *
     */
    public ParamValuesRequest createParamValuesRequest() {
        return new ParamValuesRequest();
    }

    /**
     * Create an instance of {@link MultValuesListpartRequest }
     *
     */
    public MultValuesListpartRequest createMultValuesListpartRequest() {
        return new MultValuesListpartRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     *
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link TargetParamValuesRequest }
     *
     */
    public TargetParamValuesRequest createTargetParamValuesRequest() {
        return new TargetParamValuesRequest();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractServiceParametersWriteRequest }{@code >}}
     *
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractserviceparameterswrite", name = "contractServiceParametersWriteRequest")
    public JAXBElement<ContractServiceParametersWriteRequest> createContractServiceParametersWriteRequest(ContractServiceParametersWriteRequest value) {
        return new JAXBElement<ContractServiceParametersWriteRequest>(_ContractServiceParametersWriteRequest_QNAME, ContractServiceParametersWriteRequest.class, null, value);
    }

}
