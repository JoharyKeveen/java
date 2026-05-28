
package com.client.lib.ericsson.ws_cil_5.allowedrateplansread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for numRpListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="numRpListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rpVscode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpShdes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rpDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="contractedServicesList" type="{http://ericsson.com/services/ws_CIL_5/allowedrateplansread}contractedServicesListResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "numRpListpartResponse", propOrder = {

})
public class NumRpListpartResponse {

    protected Long rpcode;
    protected String rpcodePub;
    protected Long rpVscode;
    protected String rpShdes;
    protected String rpDes;
    protected ContractedServicesListResponse contractedServicesList;

    /**
     * Gets the value of the rpcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpcode() {
        return rpcode;
    }

    /**
     * Sets the value of the rpcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpcode(Long value) {
        this.rpcode = value;
    }

    /**
     * Gets the value of the rpcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpcodePub() {
        return rpcodePub;
    }

    /**
     * Sets the value of the rpcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpcodePub(String value) {
        this.rpcodePub = value;
    }

    /**
     * Gets the value of the rpVscode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpVscode() {
        return rpVscode;
    }

    /**
     * Sets the value of the rpVscode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpVscode(Long value) {
        this.rpVscode = value;
    }

    /**
     * Gets the value of the rpShdes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpShdes() {
        return rpShdes;
    }

    /**
     * Sets the value of the rpShdes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpShdes(String value) {
        this.rpShdes = value;
    }

    /**
     * Gets the value of the rpDes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpDes() {
        return rpDes;
    }

    /**
     * Sets the value of the rpDes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpDes(String value) {
        this.rpDes = value;
    }

    /**
     * Gets the value of the contractedServicesList property.
     * 
     * @return
     *     possible object is
     *     {@link ContractedServicesListResponse }
     *     
     */
    public ContractedServicesListResponse getContractedServicesList() {
        return contractedServicesList;
    }

    /**
     * Sets the value of the contractedServicesList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractedServicesListResponse }
     *     
     */
    public void setContractedServicesList(ContractedServicesListResponse value) {
        this.contractedServicesList = value;
    }

}
