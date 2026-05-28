
package com.client.lib.ericsson.ws_cil_5.contractresourcesreplace;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour inputAttributes complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="resType" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="oldResNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="resId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hlcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="npcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="piId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="smcId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="puk" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="puk2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="reason" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="retention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="activDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="directoryNumbers" type="{http://ericsson.com/services/ws_CIL_5/contractresourcesreplace}directoryNumbersRequest" minOccurs="0"/>
 *         &lt;element name="ports" type="{http://ericsson.com/services/ws_CIL_5/contractresourcesreplace}portsRequest" minOccurs="0"/>
 *         &lt;element name="instanceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="instanceIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requestIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="effectiveDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {

    protected BigInteger resType;
    protected String oldResNum;
    protected Long resId;
    protected Long hlcode;
    protected String hlcodePub;
    protected Long npcode;
    protected String npcodePub;
    protected Long piId;
    protected Long smcId;
    protected String puk;
    protected String puk2;
    protected Long reason;
    protected BigInteger retention;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar activDate;
    protected DirectoryNumbersRequest directoryNumbers;
    protected PortsRequest ports;
    protected Long instanceId;
    protected String instanceIdPub;
    protected String requestIdPub;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar effectiveDate;
    protected Long coId;
    protected String coIdPub;
    protected String dirnum;

    /**
     * Obtient la valeur de la propriété resType.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getResType() {
        return resType;
    }

    /**
     * Définit la valeur de la propriété resType.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setResType(BigInteger value) {
        this.resType = value;
    }

    /**
     * Obtient la valeur de la propriété oldResNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldResNum() {
        return oldResNum;
    }

    /**
     * Définit la valeur de la propriété oldResNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldResNum(String value) {
        this.oldResNum = value;
    }

    /**
     * Obtient la valeur de la propriété resId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getResId() {
        return resId;
    }

    /**
     * Définit la valeur de la propriété resId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setResId(Long value) {
        this.resId = value;
    }

    /**
     * Obtient la valeur de la propriété hlcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHlcode() {
        return hlcode;
    }

    /**
     * Définit la valeur de la propriété hlcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHlcode(Long value) {
        this.hlcode = value;
    }

    /**
     * Obtient la valeur de la propriété hlcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHlcodePub() {
        return hlcodePub;
    }

    /**
     * Définit la valeur de la propriété hlcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHlcodePub(String value) {
        this.hlcodePub = value;
    }

    /**
     * Obtient la valeur de la propriété npcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNpcode() {
        return npcode;
    }

    /**
     * Définit la valeur de la propriété npcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNpcode(Long value) {
        this.npcode = value;
    }

    /**
     * Obtient la valeur de la propriété npcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNpcodePub() {
        return npcodePub;
    }

    /**
     * Définit la valeur de la propriété npcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNpcodePub(String value) {
        this.npcodePub = value;
    }

    /**
     * Obtient la valeur de la propriété piId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPiId() {
        return piId;
    }

    /**
     * Définit la valeur de la propriété piId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPiId(Long value) {
        this.piId = value;
    }

    /**
     * Obtient la valeur de la propriété smcId.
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
     * Définit la valeur de la propriété smcId.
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
     * Obtient la valeur de la propriété puk.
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
     * Définit la valeur de la propriété puk.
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
     * Obtient la valeur de la propriété puk2.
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
     * Définit la valeur de la propriété puk2.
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
     * Obtient la valeur de la propriété reason.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getReason() {
        return reason;
    }

    /**
     * Définit la valeur de la propriété reason.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setReason(Long value) {
        this.reason = value;
    }

    /**
     * Obtient la valeur de la propriété retention.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRetention() {
        return retention;
    }

    /**
     * Définit la valeur de la propriété retention.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRetention(BigInteger value) {
        this.retention = value;
    }

    /**
     * Obtient la valeur de la propriété activDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getActivDate() {
        return activDate;
    }

    /**
     * Définit la valeur de la propriété activDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setActivDate(XMLGregorianCalendar value) {
        this.activDate = value;
    }

    /**
     * Obtient la valeur de la propriété directoryNumbers.
     * 
     * @return
     *     possible object is
     *     {@link DirectoryNumbersRequest }
     *     
     */
    public DirectoryNumbersRequest getDirectoryNumbers() {
        return directoryNumbers;
    }

    /**
     * Définit la valeur de la propriété directoryNumbers.
     * 
     * @param value
     *     allowed object is
     *     {@link DirectoryNumbersRequest }
     *     
     */
    public void setDirectoryNumbers(DirectoryNumbersRequest value) {
        this.directoryNumbers = value;
    }

    /**
     * Obtient la valeur de la propriété ports.
     * 
     * @return
     *     possible object is
     *     {@link PortsRequest }
     *     
     */
    public PortsRequest getPorts() {
        return ports;
    }

    /**
     * Définit la valeur de la propriété ports.
     * 
     * @param value
     *     allowed object is
     *     {@link PortsRequest }
     *     
     */
    public void setPorts(PortsRequest value) {
        this.ports = value;
    }

    /**
     * Obtient la valeur de la propriété instanceId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getInstanceId() {
        return instanceId;
    }

    /**
     * Définit la valeur de la propriété instanceId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setInstanceId(Long value) {
        this.instanceId = value;
    }

    /**
     * Obtient la valeur de la propriété instanceIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstanceIdPub() {
        return instanceIdPub;
    }

    /**
     * Définit la valeur de la propriété instanceIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstanceIdPub(String value) {
        this.instanceIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété requestIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRequestIdPub() {
        return requestIdPub;
    }

    /**
     * Définit la valeur de la propriété requestIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRequestIdPub(String value) {
        this.requestIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété effectiveDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Définit la valeur de la propriété effectiveDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEffectiveDate(XMLGregorianCalendar value) {
        this.effectiveDate = value;
    }

    /**
     * Obtient la valeur de la propriété coId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoId() {
        return coId;
    }

    /**
     * Définit la valeur de la propriété coId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoId(Long value) {
        this.coId = value;
    }

    /**
     * Obtient la valeur de la propriété coIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoIdPub() {
        return coIdPub;
    }

    /**
     * Définit la valeur de la propriété coIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoIdPub(String value) {
        this.coIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété dirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirnum() {
        return dirnum;
    }

    /**
     * Définit la valeur de la propriété dirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnum(String value) {
        this.dirnum = value;
    }

}
