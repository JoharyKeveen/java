
package com.client.lib.ericsson.ws_cil_5.allowedrateplansread;

import com.client.lib.ericsson.ws_reponse.WsReponse;
import com.fasterxml.jackson.annotation.JsonInclude;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for allowedRateplansReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="allowedRateplansReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="defPrgRpCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="numRp" type="{http://ericsson.com/services/ws_CIL_5/allowedrateplansread}numRpResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "allowedRateplansReadResponse", propOrder = {

})
@XmlRootElement(name = "allowedRateplansReadResponse")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AllowedRateplansReadResponse extends WsReponse {

    protected Long defPrgRpCode;
    protected NumRpResponse numRp;

    /**
     * Gets the value of the defPrgRpCode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDefPrgRpCode() {
        return defPrgRpCode;
    }

    /**
     * Sets the value of the defPrgRpCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDefPrgRpCode(Long value) {
        this.defPrgRpCode = value;
    }

    /**
     * Gets the value of the numRp property.
     * 
     * @return
     *     possible object is
     *     {@link NumRpResponse }
     *     
     */
    public NumRpResponse getNumRp() {
        return numRp;
    }

    /**
     * Sets the value of the numRp property.
     * 
     * @param value
     *     allowed object is
     *     {@link NumRpResponse }
     *     
     */
    public void setNumRp(NumRpResponse value) {
        this.numRp = value;
    }

    @Override
    public String toString() {
        return "AllowedRateplansReadResponse{" +
                "defPrgRpCode=" + defPrgRpCode +
                ", numRp=" + numRp +
                '}';
    }
}
