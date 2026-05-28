
package com.client.lib.ericsson.ws_cmi_5.fafnumberread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for fAFNumberDTO complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="fAFNumberDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contract" type="{http://ericsson.com/services/ws_CMI_5/fafnumberread}referenceDTO" minOccurs="0"/>
 *         &lt;element name="fafInformations" type="{http://ericsson.com/services/ws_CMI_5/fafnumberread}fafsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "fAFNumberDTO", propOrder = {

})
public class FAFNumberDTO {

    protected ReferenceDTO contract;
    protected FafsResponse fafInformations;

    /**
     * Gets the value of the contract property.
     * 
     * @return
     *     possible object is
     *     {@link ReferenceDTO }
     *     
     */
    public ReferenceDTO getContract() {
        return contract;
    }

    /**
     * Sets the value of the contract property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReferenceDTO }
     *     
     */
    public void setContract(ReferenceDTO value) {
        this.contract = value;
    }

    /**
     * Gets the value of the fafInformations property.
     * 
     * @return
     *     possible object is
     *     {@link FafsResponse }
     *     
     */
    public FafsResponse getFafInformations() {
        return fafInformations;
    }

    /**
     * Sets the value of the fafInformations property.
     * 
     * @param value
     *     allowed object is
     *     {@link FafsResponse }
     *     
     */
    public void setFafInformations(FafsResponse value) {
        this.fafInformations = value;
    }

}
