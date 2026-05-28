//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.01 � 04:40:43 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.customernew;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cil_5.contractssearch package. 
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

    private final static QName _CustomerNewRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/customernew", "customerNewRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cil_5.customerNew
     * 
     */
    public ObjectFactory() {
    }


    /**
     * Create an instance of {@link CustomerNewRequest }
     * 
     */
    public CustomerNewRequest createContractsSearchRequest() {
        return new CustomerNewRequest();
    }


    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }


    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/customernew", name = "customerNewRequest")
    public JAXBElement<CustomerNewRequest> createContractsSearchRequest(CustomerNewRequest value) {
        return new JAXBElement<CustomerNewRequest>(_CustomerNewRequest_QNAME, CustomerNewRequest.class, null, value);
    }

}
