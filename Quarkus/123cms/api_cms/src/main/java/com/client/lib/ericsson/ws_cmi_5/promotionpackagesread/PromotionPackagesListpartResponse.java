
package com.client.lib.ericsson.ws_cmi_5.promotionpackagesread;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for promotionPackagesListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="promotionPackagesListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="ppId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ppShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ppDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ppAvailableFrom" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="ppAvailableUntil" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="ppAssgDesc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ppAssgnPeriod" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ppScope" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ppLevel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ppAssgMethodCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ppPurpose" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "promotionPackagesListpartResponse", propOrder = {

})
@XmlRootElement(name = "promotionPackagesListpartResponse")
public class PromotionPackagesListpartResponse {

    protected Long ppId;
    protected String ppShdes;
    protected String ppDes;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar ppAvailableFrom;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar ppAvailableUntil;
    protected String ppAssgDesc;
    protected Long ppAssgnPeriod;
    protected String ppScope;
    protected String ppLevel;
    protected String ppAssgMethodCode;
    protected Long ppPurpose;

    /**
     * Gets the value of the ppId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPpId() {
        return ppId;
    }

    /**
     * Sets the value of the ppId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPpId(Long value) {
        this.ppId = value;
    }

    /**
     * Gets the value of the ppShdes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPpShdes() {
        return ppShdes;
    }

    /**
     * Sets the value of the ppShdes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPpShdes(String value) {
        this.ppShdes = value;
    }

    /**
     * Gets the value of the ppDes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPpDes() {
        return ppDes;
    }

    /**
     * Sets the value of the ppDes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPpDes(String value) {
        this.ppDes = value;
    }

    /**
     * Gets the value of the ppAvailableFrom property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPpAvailableFrom() {
        return ppAvailableFrom;
    }

    /**
     * Sets the value of the ppAvailableFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPpAvailableFrom(XMLGregorianCalendar value) {
        this.ppAvailableFrom = value;
    }

    /**
     * Gets the value of the ppAvailableUntil property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPpAvailableUntil() {
        return ppAvailableUntil;
    }

    /**
     * Sets the value of the ppAvailableUntil property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPpAvailableUntil(XMLGregorianCalendar value) {
        this.ppAvailableUntil = value;
    }

    /**
     * Gets the value of the ppAssgDesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPpAssgDesc() {
        return ppAssgDesc;
    }

    /**
     * Sets the value of the ppAssgDesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPpAssgDesc(String value) {
        this.ppAssgDesc = value;
    }

    /**
     * Gets the value of the ppAssgnPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPpAssgnPeriod() {
        return ppAssgnPeriod;
    }

    /**
     * Sets the value of the ppAssgnPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPpAssgnPeriod(Long value) {
        this.ppAssgnPeriod = value;
    }

    /**
     * Gets the value of the ppScope property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPpScope() {
        return ppScope;
    }

    /**
     * Sets the value of the ppScope property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPpScope(String value) {
        this.ppScope = value;
    }

    /**
     * Gets the value of the ppLevel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPpLevel() {
        return ppLevel;
    }

    /**
     * Sets the value of the ppLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPpLevel(String value) {
        this.ppLevel = value;
    }

    /**
     * Gets the value of the ppAssgMethodCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPpAssgMethodCode() {
        return ppAssgMethodCode;
    }

    /**
     * Sets the value of the ppAssgMethodCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPpAssgMethodCode(String value) {
        this.ppAssgMethodCode = value;
    }

    /**
     * Gets the value of the ppPurpose property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPpPurpose() {
        return ppPurpose;
    }

    /**
     * Sets the value of the ppPurpose property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPpPurpose(Long value) {
        this.ppPurpose = value;
    }

}
