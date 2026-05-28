
package com.client.lib.ericsson.ws_cil_5.serviceparametersread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for serviceParametersReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="serviceParametersReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="numServ" type="{http://ericsson.com/services/ws_CIL_5/serviceparametersread}numServResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "serviceParametersReadResponse", propOrder = {

})
public class ServiceParametersReadResponse {

    protected NumServResponse numServ;

    /**
     * Gets the value of the numServ property.
     * 
     * @return
     *     possible object is
     *     {@link NumServResponse }
     *     
     */
    public NumServResponse getNumServ() {
        return numServ;
    }

    /**
     * Sets the value of the numServ property.
     * 
     * @param value
     *     allowed object is
     *     {@link NumServResponse }
     *     
     */
    public void setNumServ(NumServResponse value) {
        this.numServ = value;
    }

}
