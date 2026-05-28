
package com.client.lib.ericsson.ws_cil_5.allowedservicesread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for listSpCodeListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="listSpCodeListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="listSnCode" type="{http://ericsson.com/services/ws_CIL_5/allowedservicesread}listSnCodeResponse" minOccurs="0"/>
 *         &lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "listSpCodeListpartResponse", propOrder = {

})
public class ListSpCodeListpartResponse {

    protected ListSnCodeResponse listSnCode;
    protected Long spcode;
    protected String spcodePub;

    /**
     * Gets the value of the listSnCode property.
     * 
     * @return
     *     possible object is
     *     {@link ListSnCodeResponse }
     *     
     */
    public ListSnCodeResponse getListSnCode() {
        return listSnCode;
    }

    /**
     * Sets the value of the listSnCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link ListSnCodeResponse }
     *     
     */
    public void setListSnCode(ListSnCodeResponse value) {
        this.listSnCode = value;
    }

    /**
     * Gets the value of the spcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSpcode() {
        return spcode;
    }

    /**
     * Sets the value of the spcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSpcode(Long value) {
        this.spcode = value;
    }

    /**
     * Gets the value of the spcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpcodePub() {
        return spcodePub;
    }

    /**
     * Sets the value of the spcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodePub(String value) {
        this.spcodePub = value;
    }

}
