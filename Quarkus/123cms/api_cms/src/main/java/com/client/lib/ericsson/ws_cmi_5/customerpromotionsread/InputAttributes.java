
package com.client.lib.ericsson.ws_cmi_5.customerpromotionsread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for inputAttributes complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="customerPromotionsReadInputDTO" type="{http://ericsson.com/services/ws_CMI_5/customerpromotionsread}customerPromotionsReadInputDTO" minOccurs="0"/>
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

    protected CustomerPromotionsReadInputDTO customerPromotionsReadInputDTO;

    /**
     * Gets the value of the customerPromotionsReadInputDTO property.
     * 
     * @return
     *     possible object is
     *     {@link CustomerPromotionsReadInputDTO }
     *     
     */
    public CustomerPromotionsReadInputDTO getCustomerPromotionsReadInputDTO() {
        return customerPromotionsReadInputDTO;
    }

    /**
     * Sets the value of the customerPromotionsReadInputDTO property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustomerPromotionsReadInputDTO }
     *     
     */
    public void setCustomerPromotionsReadInputDTO(CustomerPromotionsReadInputDTO value) {
        this.customerPromotionsReadInputDTO = value;
    }

}
