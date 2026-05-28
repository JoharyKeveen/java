//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 02:26:20 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceresourceswrite;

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
 * generated in the com.client.lib.ericsson.ws_cil_5.contractserviceresourceswrite package.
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

    private final static QName _ContractServiceresourcesWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/contractserviceresourceswrite", "contractServicesWriteRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.contractserviceresourceswrite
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
     * Create an instance of {@link ContractServiceresourcesWriteRequest }
     * 
     */
    public ContractServiceresourcesWriteRequest createContractServiceresourcesWriteRequest() {
        return new ContractServiceresourcesWriteRequest();
    }


    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }


    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/contractserviceswrite", name = "contractServicesWriteRequest")
    public JAXBElement<ContractServiceresourcesWriteRequest> createContractServiceresourcesWriteRequest(ContractServiceresourcesWriteRequest value) {
        return new JAXBElement<ContractServiceresourcesWriteRequest>(_ContractServiceresourcesWriteRequest_QNAME, ContractServiceresourcesWriteRequest.class, null, value);
    }



}
