
package com.client.lib.ericsson.ws_cmi_5.fafnumberread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.*;


/**
 * <p>Java class for fafNumberReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="fafNumberReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="fAFNumberDTO" type="{http://ericsson.com/services/ws_CMI_5/fafnumberread}fAFNumberDTO" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "fafNumberReadResponse", propOrder = {

})
@XmlRootElement(name = "fafNumberReadResponse")
public class FafNumberReadResponse extends WsReponse {

    @XmlElement(name = "fAFNumberDTO")
    protected FAFNumberDTO fafNumberDTO;

    /**
     * Gets the value of the fafNumberDTO property.
     * 
     * @return
     *     possible object is
     *     {@link FAFNumberDTO }
     *     
     */
    public FAFNumberDTO getFAFNumberDTO() {
        return fafNumberDTO;
    }

    /**
     * Sets the value of the fafNumberDTO property.
     * 
     * @param value
     *     allowed object is
     *     {@link FAFNumberDTO }
     *     
     */
    public void setFAFNumberDTO(FAFNumberDTO value) {
        this.fafNumberDTO = value;
    }

    @Override
    public String toString() {
        return "FafNumberReadResponse{" +
                "fafNumberDTO=" + fafNumberDTO +
                '}';
    }
}
