//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.10.08 � 08:49:10 AM EAT 
//


package com.client.lib.ericsson.ws_cmi_5.contractdevicesread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;


/**
 * <p>Classe Java pour devicesListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="devicesListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="coStmedno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cdId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "devicesListpartResponse", propOrder = {

})
@XmlRootElement(name = "devicesListpartResponse")
public class DevicesListpartResponse {

    protected String coStmedno;
    protected BigInteger cdId;
    protected Long smcId;
    protected Long coStmedDealerId;
    protected String coStmedDealerIdPub;
    protected Long idE;
    protected Long idG;
    protected String descE;
    protected String descG;
    protected String puk;
    protected String puk2;
    protected String pin;
    protected String pin2;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar smModdate;
    protected String smLastModUser;
    protected String deviceStatus;
    protected PortsResponse ports;
    protected DirectoryNumbersResponse directoryNumbers;

    /**
     * Obtient la valeur de la propri�t� coStmedno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoStmedno() {
        return coStmedno;
    }

    /**
     * D�finit la valeur de la propri�t� coStmedno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoStmedno(String value) {
        this.coStmedno = value;
    }

    /**
     * Obtient la valeur de la propri�t� cdId.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCdId() {
        return cdId;
    }

    /**
     * D�finit la valeur de la propri�t� cdId.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCdId(BigInteger value) {
        this.cdId = value;
    }

    /**
     * Obtient la valeur de la propri�t� smcId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSmcId() {
        return smcId;
    }

    /**
     * D�finit la valeur de la propri�t� smcId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSmcId(Long value) {
        this.smcId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coStmedDealerId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoStmedDealerId() {
        return coStmedDealerId;
    }

    /**
     * D�finit la valeur de la propri�t� coStmedDealerId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoStmedDealerId(Long value) {
        this.coStmedDealerId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coStmedDealerIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoStmedDealerIdPub() {
        return coStmedDealerIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� coStmedDealerIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoStmedDealerIdPub(String value) {
        this.coStmedDealerIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� idE.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getIdE() {
        return idE;
    }

    /**
     * D�finit la valeur de la propri�t� idE.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setIdE(Long value) {
        this.idE = value;
    }

    /**
     * Obtient la valeur de la propri�t� idG.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getIdG() {
        return idG;
    }

    /**
     * D�finit la valeur de la propri�t� idG.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setIdG(Long value) {
        this.idG = value;
    }

    /**
     * Obtient la valeur de la propri�t� descE.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescE() {
        return descE;
    }

    /**
     * D�finit la valeur de la propri�t� descE.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescE(String value) {
        this.descE = value;
    }

    /**
     * Obtient la valeur de la propri�t� descG.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescG() {
        return descG;
    }

    /**
     * D�finit la valeur de la propri�t� descG.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescG(String value) {
        this.descG = value;
    }

    /**
     * Obtient la valeur de la propri�t� puk.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPuk() {
        return puk;
    }

    /**
     * D�finit la valeur de la propri�t� puk.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPuk(String value) {
        this.puk = value;
    }

    /**
     * Obtient la valeur de la propri�t� puk2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPuk2() {
        return puk2;
    }

    /**
     * D�finit la valeur de la propri�t� puk2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPuk2(String value) {
        this.puk2 = value;
    }

    /**
     * Obtient la valeur de la propri�t� pin.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPin() {
        return pin;
    }

    /**
     * D�finit la valeur de la propri�t� pin.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPin(String value) {
        this.pin = value;
    }

    /**
     * Obtient la valeur de la propri�t� pin2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPin2() {
        return pin2;
    }

    /**
     * D�finit la valeur de la propri�t� pin2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPin2(String value) {
        this.pin2 = value;
    }

    /**
     * Obtient la valeur de la propri�t� smModdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSmModdate() {
        return smModdate;
    }

    /**
     * D�finit la valeur de la propri�t� smModdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSmModdate(XMLGregorianCalendar value) {
        this.smModdate = value;
    }

    /**
     * Obtient la valeur de la propri�t� smLastModUser.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSmLastModUser() {
        return smLastModUser;
    }

    /**
     * D�finit la valeur de la propri�t� smLastModUser.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSmLastModUser(String value) {
        this.smLastModUser = value;
    }

    /**
     * Obtient la valeur de la propri�t� deviceStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeviceStatus() {
        return deviceStatus;
    }

    /**
     * D�finit la valeur de la propri�t� deviceStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeviceStatus(String value) {
        this.deviceStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� ports.
     * 
     * @return
     *     possible object is
     *     {@link PortsResponse }
     *     
     */
    public PortsResponse getPorts() {
        return ports;
    }

    /**
     * D�finit la valeur de la propri�t� ports.
     * 
     * @param value
     *     allowed object is
     *     {@link PortsResponse }
     *     
     */
    public void setPorts(PortsResponse value) {
        this.ports = value;
    }

    /**
     * Obtient la valeur de la propri�t� directoryNumbers.
     * 
     * @return
     *     possible object is
     *     {@link DirectoryNumbersResponse }
     *     
     */
    public DirectoryNumbersResponse getDirectoryNumbers() {
        return directoryNumbers;
    }

    /**
     * D�finit la valeur de la propri�t� directoryNumbers.
     * 
     * @param value
     *     allowed object is
     *     {@link DirectoryNumbersResponse }
     *     
     */
    public void setDirectoryNumbers(DirectoryNumbersResponse value) {
        this.directoryNumbers = value;
    }

}
