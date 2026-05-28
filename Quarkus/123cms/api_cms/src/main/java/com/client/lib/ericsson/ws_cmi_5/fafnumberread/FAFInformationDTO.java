
package com.client.lib.ericsson.ws_cmi_5.fafnumberread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for fAFInformationDTO complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="fAFInformationDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="fafElement" type="{http://ericsson.com/services/ws_CMI_5/fafnumberread}referenceDTO" minOccurs="0"/>
 *         &lt;element name="customer" type="{http://ericsson.com/services/ws_CMI_5/fafnumberread}referenceDTO" minOccurs="0"/>
 *         &lt;element name="fafNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numberingPlan" type="{http://ericsson.com/services/ws_CMI_5/fafnumberread}referenceDTO" minOccurs="0"/>
 *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fafIndicator" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="fafIndicatorExtKey" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "fAFInformationDTO", propOrder = {

})
public class FAFInformationDTO {

    protected ReferenceDTO fafElement;
    protected ReferenceDTO customer;
    protected String fafNumber;
    protected ReferenceDTO numberingPlan;
    protected String description;
    protected Long fafIndicator;
    protected Long fafIndicatorExtKey;
    protected Boolean pendingFlag;

    /**
     * Gets the value of the fafElement property.
     * 
     * @return
     *     possible object is
     *     {@link ReferenceDTO }
     *     
     */
    public ReferenceDTO getFafElement() {
        return fafElement;
    }

    /**
     * Sets the value of the fafElement property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReferenceDTO }
     *     
     */
    public void setFafElement(ReferenceDTO value) {
        this.fafElement = value;
    }

    /**
     * Gets the value of the customer property.
     * 
     * @return
     *     possible object is
     *     {@link ReferenceDTO }
     *     
     */
    public ReferenceDTO getCustomer() {
        return customer;
    }

    /**
     * Sets the value of the customer property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReferenceDTO }
     *     
     */
    public void setCustomer(ReferenceDTO value) {
        this.customer = value;
    }

    /**
     * Gets the value of the fafNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFafNumber() {
        return fafNumber;
    }

    /**
     * Sets the value of the fafNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFafNumber(String value) {
        this.fafNumber = value;
    }

    /**
     * Gets the value of the numberingPlan property.
     * 
     * @return
     *     possible object is
     *     {@link ReferenceDTO }
     *     
     */
    public ReferenceDTO getNumberingPlan() {
        return numberingPlan;
    }

    /**
     * Sets the value of the numberingPlan property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReferenceDTO }
     *     
     */
    public void setNumberingPlan(ReferenceDTO value) {
        this.numberingPlan = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the fafIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFafIndicator() {
        return fafIndicator;
    }

    /**
     * Sets the value of the fafIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFafIndicator(Long value) {
        this.fafIndicator = value;
    }

    /**
     * Gets the value of the fafIndicatorExtKey property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFafIndicatorExtKey() {
        return fafIndicatorExtKey;
    }

    /**
     * Sets the value of the fafIndicatorExtKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFafIndicatorExtKey(Long value) {
        this.fafIndicatorExtKey = value;
    }

    /**
     * Gets the value of the pendingFlag property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isPendingFlag() {
        return pendingFlag;
    }

    /**
     * Sets the value of the pendingFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setPendingFlag(Boolean value) {
        this.pendingFlag = value;
    }

}
