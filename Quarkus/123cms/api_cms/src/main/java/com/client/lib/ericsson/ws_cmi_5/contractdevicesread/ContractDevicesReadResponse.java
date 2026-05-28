//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.10.08 � 08:49:10 AM EAT 
//


package com.client.lib.ericsson.ws_cmi_5.contractdevicesread;

import com.client.lib.ericsson.ws_reponse.WsReponse;
import org.joda.time.DateTime;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour contractDevicesReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractDevicesReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="plcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="hlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hlcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coStmedno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="smcId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coStmedDealerId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coStmedDealerIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="idE" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="idG" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="descE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="descG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="puk" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="puk2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pin2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="smModdate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="smLastModUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="deviceStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ports" type="{http://ericsson.com/services/ws_CMI_5/contractdevicesread}portsResponse" minOccurs="0"/>
 *         &lt;element name="directoryNumbers" type="{http://ericsson.com/services/ws_CMI_5/contractdevicesread}directoryNumbersResponse" minOccurs="0"/>
 *         &lt;element name="coStmedno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="smcId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coStmedDealerId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coStmedDealerIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="idE" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="idG" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="descE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="descG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="puk" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="puk2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pin2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="smModdate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="smLastModUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="deviceStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ports" type="{http://ericsson.com/services/ws_CMI_5/contractdevicesread}portsResponse" minOccurs="0"/>
 *         &lt;element name="directoryNumbers" type="{http://ericsson.com/services/ws_CMI_5/contractdevicesread}directoryNumbersResponse" minOccurs="0"/>
 *         &lt;element name="devices" type="{http://ericsson.com/services/ws_CMI_5/contractdevicesread}devicesResponse" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractDevicesReadResponse", propOrder = {

})
@XmlRootElement(name = "contractDevicesReadResponse")
public class ContractDevicesReadResponse extends WsReponse {
    protected long plcode;
    protected String plcodePub;
    protected long hlcode;
    protected String hlcodePub;
    protected String coStmedno;
    protected long smcId;
    protected long coStmedDealerId;
    protected String coStmedDealerIdPub;
    protected long idE;
    protected long idG;
    protected String descE;
    protected String descG;
    protected String puk;
    protected String puk2;
    protected String pin;
    protected String pin2;
    //protected DateTime smModdate; : modification suite à une conflit entre joda tile et jsonb
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar smModdate;

    protected String smLastModUser;
    protected String deviceStatus;
    protected PortsResponse ports;
    protected DirectoryNumbersResponse directoryNumbers;
    protected DevicesResponse devices;
    protected long coId;
    protected String coIdPub;

    public long getPlcode() {
        return plcode;
    }

    public void setPlcode(long plcode) {
        this.plcode = plcode;
    }

    public String getPlcodePub() {
        return plcodePub;
    }

    public void setPlcodePub(String plcodePub) {
        this.plcodePub = plcodePub;
    }

    public long getHlcode() {
        return hlcode;
    }

    public void setHlcode(long hlcode) {
        this.hlcode = hlcode;
    }

    public String getHlcodePub() {
        return hlcodePub;
    }

    public void setHlcodePub(String hlcodePub) {
        this.hlcodePub = hlcodePub;
    }

    public String getCoStmedno() {
        return coStmedno;
    }

    public void setCoStmedno(String coStmedno) {
        this.coStmedno = coStmedno;
    }

    public long getSmcId() {
        return smcId;
    }

    public void setSmcId(long smcId) {
        this.smcId = smcId;
    }

    public long getCoStmedDealerId() {
        return coStmedDealerId;
    }

    public void setCoStmedDealerId(long coStmedDealerId) {
        this.coStmedDealerId = coStmedDealerId;
    }

    public String getCoStmedDealerIdPub() {
        return coStmedDealerIdPub;
    }

    public void setCoStmedDealerIdPub(String coStmedDealerIdPub) {
        this.coStmedDealerIdPub = coStmedDealerIdPub;
    }

    public long getIdE() {
        return idE;
    }

    public void setIdE(long idE) {
        this.idE = idE;
    }

    public long getIdG() {
        return idG;
    }

    public void setIdG(long idG) {
        this.idG = idG;
    }

    public String getDescE() {
        return descE;
    }

    public void setDescE(String descE) {
        this.descE = descE;
    }

    public String getDescG() {
        return descG;
    }

    public void setDescG(String descG) {
        this.descG = descG;
    }

    public String getPuk() {
        return puk;
    }

    public void setPuk(String puk) {
        this.puk = puk;
    }

    public String getPuk2() {
        return puk2;
    }

    public void setPuk2(String puk2) {
        this.puk2 = puk2;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getPin2() {
        return pin2;
    }

    public void setPin2(String pin2) {
        this.pin2 = pin2;
    }

//    public DateTime getSmModdate() {
//        return smModdate;
//    }
//
//    public void setSmModdate(DateTime smModdate) {
//        this.smModdate = smModdate;
//    }


    public XMLGregorianCalendar getSmModdate() {
        return smModdate;
    }

    public void setSmModdate(XMLGregorianCalendar smModdate) {
        this.smModdate = smModdate;
    }

    public String getSmLastModUser() {
        return smLastModUser;
    }

    public void setSmLastModUser(String smLastModUser) {
        this.smLastModUser = smLastModUser;
    }

    public String getDeviceStatus() {
        return deviceStatus;
    }

    public void setDeviceStatus(String deviceStatus) {
        this.deviceStatus = deviceStatus;
    }

    public PortsResponse getPorts() {
        return ports;
    }

    public void setPorts(PortsResponse ports) {
        this.ports = ports;
    }

    public DirectoryNumbersResponse getDirectoryNumbers() {
        return directoryNumbers;
    }

    public void setDirectoryNumbers(DirectoryNumbersResponse directoryNumbers) {
        this.directoryNumbers = directoryNumbers;
    }

    public DevicesResponse getDevices() {
        return devices;
    }

    public void setDevices(DevicesResponse devices) {
        this.devices = devices;
    }

    public long getCoId() {
        return coId;
    }

    public void setCoId(long coId) {
        this.coId = coId;
    }

    public String getCoIdPub() {
        return coIdPub;
    }

    public void setCoIdPub(String coIdPub) {
        this.coIdPub = coIdPub;
    }

    @Override
    public String toString() {
        return "ContractDevicesReadResponse{" +
                "plcode=" + plcode +
                ", plcodePub='" + plcodePub + '\'' +
                ", hlcode=" + hlcode +
                ", hlcodePub='" + hlcodePub + '\'' +
                ", coStmedno='" + coStmedno + '\'' +
                ", smcId=" + smcId +
                ", coStmedDealerId=" + coStmedDealerId +
                ", coStmedDealerIdPub='" + coStmedDealerIdPub + '\'' +
                ", idE=" + idE +
                ", idG=" + idG +
                ", descE='" + descE + '\'' +
                ", descG='" + descG + '\'' +
                ", puk='" + puk + '\'' +
                ", puk2='" + puk2 + '\'' +
                ", pin='" + pin + '\'' +
                ", pin2='" + pin2 + '\'' +
                ", smModdate=" + smModdate +
                ", smLastModUser='" + smLastModUser + '\'' +
                ", deviceStatus='" + deviceStatus + '\'' +
                ", ports=" + ports +
                ", directoryNumbers=" + directoryNumbers +
                ", devices=" + devices +
                ", coId=" + coId +
                ", coIdPub='" + coIdPub + '\'' +
                '}';
    }

    /*@XmlElementRefs({
        @XmlElementRef(name = "hlcodePub", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "coStmedDealerId", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "hlcode", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "coStmedno", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "puk", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "smLastModUser", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "pin", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "coId", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "coIdPub", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "ports", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "smcId", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "descG", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "coStmedDealerIdPub", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "plcode", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "idG", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "descE", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "directoryNumbers", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "idE", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "smModdate", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "deviceStatus", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "puk2", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "plcodePub", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "pin2", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false),
        @XmlElementRef(name = "devices", namespace = "http://ericsson.com/services/ws_CMI_5/contractdevicesread", type = JAXBElement.class, required = false)
    })
    protected List<JAXBElement<?>> content;

    /**
     * Obtient le reste du mod�le de contenu. 
     * 
     * <p>
     * Vous obtenez la propri�t� "catch-all" pour la raison suivante : 
     * Le nom de champ "CoStmedno" est utilis� par deux parties diff�rentes d'un sch�ma. Reportez-vous � : 
     * ligne 102 sur file:/C:/Users/ari_tmp/Desktop/Projets/WSDL/ws_CMI_5_ContractDevicesReadService.wsdl
     * ligne 70 sur file:/C:/Users/ari_tmp/Desktop/Projets/WSDL/ws_CMI_5_ContractDevicesReadService.wsdl
     * <p>
     * Pour vous d�barrasser de cette propri�t�, appliquez une personnalisation de propri�t� � l'une 
     * des deux d�clarations suivantes afin de modifier leurs noms : 
     * Gets the value of the content property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the content property.
     * 
     * <p>
     * For test.example, to add a new item, do as follows:
     * <pre>
     *    getContent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link Long }{@code >}
     * {@link JAXBElement }{@code <}{@link Long }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link Long }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link PortsResponse }{@code >}
     * {@link JAXBElement }{@code <}{@link Long }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link Long }{@code >}
     * {@link JAXBElement }{@code <}{@link Long }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link DirectoryNumbersResponse }{@code >}
     * {@link JAXBElement }{@code <}{@link Long }{@code >}
     * {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link String }{@code >}
     * {@link JAXBElement }{@code <}{@link DevicesResponse }{@code >}
     * 
     * 
     */
    /*public List<JAXBElement<?>> getContent() {
        if (content == null) {
            content = new ArrayList<JAXBElement<?>>();
        }
        return this.content;
    }*/



}
