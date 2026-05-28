//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.07 � 12:30:45 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.balancesread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.balancesread package.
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

    private final static QName _BalancesReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/balancesread", "balancesReadResponse");
    private final static QName _BalancesReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/balancesread", "balancesReadRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.balancesread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link BalancesReadRequest }
     * 
     */
    public BalancesReadRequest createBalancesReadRequest() {
        return new BalancesReadRequest();
    }

    /**
     * Create an instance of {@link BalancesReadResponse }
     * 
     */
    public BalancesReadResponse createBalancesReadResponse() {
        return new BalancesReadResponse();
    }

    /**
     * Create an instance of {@link BalancesResponse }
     * 
     */
    public BalancesResponse createBalancesResponse() {
        return new BalancesResponse();
    }

    /**
     * Create an instance of {@link BalancesListpartResponse }
     * 
     */
    public BalancesListpartResponse createBalancesListpartResponse() {
        return new BalancesListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BalancesReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/balancesread", name = "balancesReadResponse")
    public JAXBElement<BalancesReadResponse> createBalancesReadResponse(BalancesReadResponse value) {
        return new JAXBElement<BalancesReadResponse>(_BalancesReadResponse_QNAME, BalancesReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BalancesReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/balancesread", name = "balancesReadRequest")
    public JAXBElement<BalancesReadRequest> createBalancesReadRequest(BalancesReadRequest value) {
        return new JAXBElement<BalancesReadRequest>(_BalancesReadRequest_QNAME, BalancesReadRequest.class, null, value);
    }

}
