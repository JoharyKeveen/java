
package com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread;

import com.client.lib.lhsws.money.Money;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for freeUnitsListListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="freeUnitsListListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="fuPackId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fuPackIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fupPacEl" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fupPacElv" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fupAccKey" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fupAccHist" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fupRateVol" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fupRndVol" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fupRateCl" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fupFreeAm" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="fupFreeExtTax" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="freeUnitOption" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "freeUnitsListListpartResponse", propOrder = {

})
@XmlRootElement(name = "freeUnitsListListpartResponse")
public class FreeUnitsListListpartResponse {

    protected Long fuPackId;
    protected String fuPackIdPub;
    protected Long fupPacEl;
    protected Long fupPacElv;
    protected Long fupAccKey;
    protected Long fupAccHist;
    protected Long fupRateVol;
    protected Long fupRndVol;
    protected Long fupRateCl;
    protected Money fupFreeAm;
    protected Double fupFreeExtTax;
    protected String freeUnitOption;

    /**
     * Gets the value of the fuPackId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFuPackId() {
        return fuPackId;
    }

    /**
     * Sets the value of the fuPackId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFuPackId(Long value) {
        this.fuPackId = value;
    }

    /**
     * Gets the value of the fuPackIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFuPackIdPub() {
        return fuPackIdPub;
    }

    /**
     * Sets the value of the fuPackIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFuPackIdPub(String value) {
        this.fuPackIdPub = value;
    }

    /**
     * Gets the value of the fupPacEl property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFupPacEl() {
        return fupPacEl;
    }

    /**
     * Sets the value of the fupPacEl property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFupPacEl(Long value) {
        this.fupPacEl = value;
    }

    /**
     * Gets the value of the fupPacElv property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFupPacElv() {
        return fupPacElv;
    }

    /**
     * Sets the value of the fupPacElv property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFupPacElv(Long value) {
        this.fupPacElv = value;
    }

    /**
     * Gets the value of the fupAccKey property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFupAccKey() {
        return fupAccKey;
    }

    /**
     * Sets the value of the fupAccKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFupAccKey(Long value) {
        this.fupAccKey = value;
    }

    /**
     * Gets the value of the fupAccHist property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFupAccHist() {
        return fupAccHist;
    }

    /**
     * Sets the value of the fupAccHist property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFupAccHist(Long value) {
        this.fupAccHist = value;
    }

    /**
     * Gets the value of the fupRateVol property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFupRateVol() {
        return fupRateVol;
    }

    /**
     * Sets the value of the fupRateVol property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFupRateVol(Long value) {
        this.fupRateVol = value;
    }

    /**
     * Gets the value of the fupRndVol property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFupRndVol() {
        return fupRndVol;
    }

    /**
     * Sets the value of the fupRndVol property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFupRndVol(Long value) {
        this.fupRndVol = value;
    }

    /**
     * Gets the value of the fupRateCl property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFupRateCl() {
        return fupRateCl;
    }

    /**
     * Sets the value of the fupRateCl property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFupRateCl(Long value) {
        this.fupRateCl = value;
    }

    /**
     * Gets the value of the fupFreeAm property.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getFupFreeAm() {
        return fupFreeAm;
    }

    /**
     * Sets the value of the fupFreeAm property.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setFupFreeAm(Money value) {
        this.fupFreeAm = value;
    }

    /**
     * Gets the value of the fupFreeExtTax property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getFupFreeExtTax() {
        return fupFreeExtTax;
    }

    /**
     * Sets the value of the fupFreeExtTax property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setFupFreeExtTax(Double value) {
        this.fupFreeExtTax = value;
    }

    /**
     * Gets the value of the freeUnitOption property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFreeUnitOption() {
        return freeUnitOption;
    }

    /**
     * Sets the value of the freeUnitOption property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFreeUnitOption(String value) {
        this.freeUnitOption = value;
    }

}
