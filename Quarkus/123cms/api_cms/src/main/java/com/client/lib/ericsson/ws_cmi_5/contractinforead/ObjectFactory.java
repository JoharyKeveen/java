
package com.client.lib.ericsson.ws_cmi_5.contractinforead;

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
 * generated in the dar.url.oma package. 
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

    private final static QName _ContractInfoReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractinforead", "contractInfoReadRequest");
    private final static QName _ContractInfoReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractinforead", "contractInfoReadResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: dar.url.oma
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractInfoReadResponse }
     * 
     */
    public ContractInfoReadResponse createContractInfoReadResponse() {
        return new ContractInfoReadResponse();
    }

    /**
     * Create an instance of {@link ContractInfoReadRequest }
     * 
     */
    public ContractInfoReadRequest createContractInfoReadRequest() {
        return new ContractInfoReadRequest();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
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
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractInfoReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractinforead", name = "contractInfoReadRequest")
    public JAXBElement<ContractInfoReadRequest> createContractInfoReadRequest(ContractInfoReadRequest value) {
        return new JAXBElement<ContractInfoReadRequest>(_ContractInfoReadRequest_QNAME, ContractInfoReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractInfoReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractinforead", name = "contractInfoReadResponse")
    public JAXBElement<ContractInfoReadResponse> createContractInfoReadResponse(ContractInfoReadResponse value) {
        return new JAXBElement<ContractInfoReadResponse>(_ContractInfoReadResponse_QNAME, ContractInfoReadResponse.class, null, value);
    }

}
