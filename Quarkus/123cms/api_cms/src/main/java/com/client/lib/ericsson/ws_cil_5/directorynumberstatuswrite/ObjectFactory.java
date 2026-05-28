
package com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite package.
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

    private final static QName _DirectoryNumberStatusWriteRequest_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/directorynumberstatuswrite", "directoryNumberStatusWriteRequest");
    private final static QName _DirectoryNumberStatusWriteResponse_QNAME = new QName("http://ericsson.com/services/ws_CIL_5/directorynumberstatuswrite", "directoryNumberStatusWriteResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link DirectoryNumberStatusWriteRequest }
     * 
     */
    public DirectoryNumberStatusWriteRequest createDirectoryNumberStatusWriteRequest() {
        return new DirectoryNumberStatusWriteRequest();
    }


    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CIL_5/directorynumberstatuswrite", name = "DirectoryNumberStatusWriteRequest")
    public JAXBElement<DirectoryNumberStatusWriteRequest> createDirectoryNumberStatusWriteRequest(DirectoryNumberStatusWriteRequest value) {
        return new JAXBElement<DirectoryNumberStatusWriteRequest>(_DirectoryNumberStatusWriteRequest_QNAME, DirectoryNumberStatusWriteRequest.class, null, value);
    }


}
