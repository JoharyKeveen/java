//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.10.08 � 08:49:10 AM EAT 
//


package com.client.lib.ericsson.ws_cmi_5.contractdevicesread;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.client.lib.ericsson.ws_cmi_5.contractdevicesread package.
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

    private final static QName _ContractDevicesReadRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "contractDevicesReadRequest");
    private final static QName _ContractDevicesReadResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "contractDevicesReadResponse");
    private final static QName _ContractDevicesReadResponseSmLastModUser_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "smLastModUser");
    private final static QName _ContractDevicesReadResponsePorts_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "ports");
    private final static QName _ContractDevicesReadResponseIdG_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "idG");
    private final static QName _ContractDevicesReadResponseCoStmedDealerIdPub_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "coStmedDealerIdPub");
    private final static QName _ContractDevicesReadResponseDeviceStatus_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "deviceStatus");
    private final static QName _ContractDevicesReadResponseHlcode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "hlcode");
    private final static QName _ContractDevicesReadResponsePin2_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "pin2");
    private final static QName _ContractDevicesReadResponseCoId_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "coId");
    private final static QName _ContractDevicesReadResponseIdE_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "idE");
    private final static QName _ContractDevicesReadResponseDescE_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "descE");
    private final static QName _ContractDevicesReadResponseDevices_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "devices");
    private final static QName _ContractDevicesReadResponsePlcodePub_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "plcodePub");
    private final static QName _ContractDevicesReadResponseDescG_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "descG");
    private final static QName _ContractDevicesReadResponsePuk_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "puk");
    private final static QName _ContractDevicesReadResponseCoStmedno_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "coStmedno");
    private final static QName _ContractDevicesReadResponseDirectoryNumbers_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "directoryNumbers");
    private final static QName _ContractDevicesReadResponseSmModdate_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "smModdate");
    private final static QName _ContractDevicesReadResponseHlcodePub_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "hlcodePub");
    private final static QName _ContractDevicesReadResponseSmcId_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "smcId");
    private final static QName _ContractDevicesReadResponsePuk2_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "puk2");
    private final static QName _ContractDevicesReadResponsePin_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "pin");
    private final static QName _ContractDevicesReadResponsePlcode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "plcode");
    private final static QName _ContractDevicesReadResponseCoIdPub_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "coIdPub");
    private final static QName _ContractDevicesReadResponseCoStmedDealerId_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/contractdevicesread", "coStmedDealerId");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.client.lib.ericsson.ws_cmi_5.contractdevicesread
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ContractDevicesReadResponse }
     * 
     */
    public ContractDevicesReadResponse createContractDevicesReadResponse() {
        return new ContractDevicesReadResponse();
    }

    /**
     * Create an instance of {@link ContractDevicesReadRequest }
     * 
     */
    public ContractDevicesReadRequest createContractDevicesReadRequest() {
        return new ContractDevicesReadRequest();
    }

    /**
     * Create an instance of {@link PortsListpartResponse }
     * 
     */
    public PortsListpartResponse createPortsListpartResponse() {
        return new PortsListpartResponse();
    }

    /**
     * Create an instance of {@link DirectoryNumbersResponse }
     * 
     */
    public DirectoryNumbersResponse createDirectoryNumbersResponse() {
        return new DirectoryNumbersResponse();
    }

    /**
     * Create an instance of {@link PortsResponse }
     * 
     */
    public PortsResponse createPortsResponse() {
        return new PortsResponse();
    }

    /**
     * Create an instance of {@link DevicesListpartResponse }
     * 
     */
    public DevicesListpartResponse createDevicesListpartResponse() {
        return new DevicesListpartResponse();
    }

    /**
     * Create an instance of {@link DirectoryNumbersListpartResponse }
     * 
     */
    public DirectoryNumbersListpartResponse createDirectoryNumbersListpartResponse() {
        return new DirectoryNumbersListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link DevicesResponse }
     * 
     */
    public DevicesResponse createDevicesResponse() {
        return new DevicesResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractDevicesReadRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "contractDevicesReadRequest")
    public JAXBElement<ContractDevicesReadRequest> createContractDevicesReadRequest(ContractDevicesReadRequest value) {
        return new JAXBElement<ContractDevicesReadRequest>(_ContractDevicesReadRequest_QNAME, ContractDevicesReadRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ContractDevicesReadResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "contractDevicesReadResponse")
    public JAXBElement<ContractDevicesReadResponse> createContractDevicesReadResponse(ContractDevicesReadResponse value) {
        return new JAXBElement<ContractDevicesReadResponse>(_ContractDevicesReadResponse_QNAME, ContractDevicesReadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "smLastModUser", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseSmLastModUser(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseSmLastModUser_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PortsResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "ports", scope = ContractDevicesReadResponse.class)
    public JAXBElement<PortsResponse> createContractDevicesReadResponsePorts(PortsResponse value) {
        return new JAXBElement<PortsResponse>(_ContractDevicesReadResponsePorts_QNAME, PortsResponse.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "idG", scope = ContractDevicesReadResponse.class)
    public JAXBElement<Long> createContractDevicesReadResponseIdG(Long value) {
        return new JAXBElement<Long>(_ContractDevicesReadResponseIdG_QNAME, Long.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "coStmedDealerIdPub", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseCoStmedDealerIdPub(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseCoStmedDealerIdPub_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "deviceStatus", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseDeviceStatus(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseDeviceStatus_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "hlcode", scope = ContractDevicesReadResponse.class)
    public JAXBElement<Long> createContractDevicesReadResponseHlcode(Long value) {
        return new JAXBElement<Long>(_ContractDevicesReadResponseHlcode_QNAME, Long.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "pin2", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponsePin2(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponsePin2_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "coId", scope = ContractDevicesReadResponse.class)
    public JAXBElement<Long> createContractDevicesReadResponseCoId(Long value) {
        return new JAXBElement<Long>(_ContractDevicesReadResponseCoId_QNAME, Long.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "idE", scope = ContractDevicesReadResponse.class)
    public JAXBElement<Long> createContractDevicesReadResponseIdE(Long value) {
        return new JAXBElement<Long>(_ContractDevicesReadResponseIdE_QNAME, Long.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "descE", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseDescE(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseDescE_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DevicesResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "devices", scope = ContractDevicesReadResponse.class)
    public JAXBElement<DevicesResponse> createContractDevicesReadResponseDevices(DevicesResponse value) {
        return new JAXBElement<DevicesResponse>(_ContractDevicesReadResponseDevices_QNAME, DevicesResponse.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "plcodePub", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponsePlcodePub(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponsePlcodePub_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "descG", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseDescG(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseDescG_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "puk", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponsePuk(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponsePuk_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "coStmedno", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseCoStmedno(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseCoStmedno_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DirectoryNumbersResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "directoryNumbers", scope = ContractDevicesReadResponse.class)
    public JAXBElement<DirectoryNumbersResponse> createContractDevicesReadResponseDirectoryNumbers(DirectoryNumbersResponse value) {
        return new JAXBElement<DirectoryNumbersResponse>(_ContractDevicesReadResponseDirectoryNumbers_QNAME, DirectoryNumbersResponse.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "smModdate", scope = ContractDevicesReadResponse.class)
    public JAXBElement<XMLGregorianCalendar> createContractDevicesReadResponseSmModdate(XMLGregorianCalendar value) {
        return new JAXBElement<XMLGregorianCalendar>(_ContractDevicesReadResponseSmModdate_QNAME, XMLGregorianCalendar.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "hlcodePub", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseHlcodePub(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseHlcodePub_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "smcId", scope = ContractDevicesReadResponse.class)
    public JAXBElement<Long> createContractDevicesReadResponseSmcId(Long value) {
        return new JAXBElement<Long>(_ContractDevicesReadResponseSmcId_QNAME, Long.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "puk2", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponsePuk2(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponsePuk2_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "pin", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponsePin(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponsePin_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "plcode", scope = ContractDevicesReadResponse.class)
    public JAXBElement<Long> createContractDevicesReadResponsePlcode(Long value) {
        return new JAXBElement<Long>(_ContractDevicesReadResponsePlcode_QNAME, Long.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "coIdPub", scope = ContractDevicesReadResponse.class)
    public JAXBElement<String> createContractDevicesReadResponseCoIdPub(String value) {
        return new JAXBElement<String>(_ContractDevicesReadResponseCoIdPub_QNAME, String.class, ContractDevicesReadResponse.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", name = "coStmedDealerId", scope = ContractDevicesReadResponse.class)
    public JAXBElement<Long> createContractDevicesReadResponseCoStmedDealerId(Long value) {
        return new JAXBElement<Long>(_ContractDevicesReadResponseCoStmedDealerId_QNAME, Long.class, ContractDevicesReadResponse.class, value);
    }

}
