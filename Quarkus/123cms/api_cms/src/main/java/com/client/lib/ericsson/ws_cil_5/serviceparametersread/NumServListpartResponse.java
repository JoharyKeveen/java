
package com.client.lib.ericsson.ws_cil_5.serviceparametersread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for numServListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="numServListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="sccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sccodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="templInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="numParam" type="{http://ericsson.com/services/ws_CIL_5/serviceparametersread}numParamResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "numServListpartResponse", propOrder = {

})
public class NumServListpartResponse {

    protected Long sccode;
    protected String sccodePub;
    protected Long sncode;
    protected String sncodePub;
    protected Boolean templInd;
    protected NumParamResponse numParam;

    /**
     * Gets the value of the sccode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSccode() {
        return sccode;
    }

    /**
     * Sets the value of the sccode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSccode(Long value) {
        this.sccode = value;
    }

    /**
     * Gets the value of the sccodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSccodePub() {
        return sccodePub;
    }

    /**
     * Sets the value of the sccodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSccodePub(String value) {
        this.sccodePub = value;
    }

    /**
     * Gets the value of the sncode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSncode() {
        return sncode;
    }

    /**
     * Sets the value of the sncode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSncode(Long value) {
        this.sncode = value;
    }

    /**
     * Gets the value of the sncodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSncodePub() {
        return sncodePub;
    }

    /**
     * Sets the value of the sncodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSncodePub(String value) {
        this.sncodePub = value;
    }

    /**
     * Gets the value of the templInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isTemplInd() {
        return templInd;
    }

    /**
     * Sets the value of the templInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setTemplInd(Boolean value) {
        this.templInd = value;
    }

    /**
     * Gets the value of the numParam property.
     * 
     * @return
     *     possible object is
     *     {@link NumParamResponse }
     *     
     */
    public NumParamResponse getNumParam() {
        return numParam;
    }

    /**
     * Sets the value of the numParam property.
     * 
     * @param value
     *     allowed object is
     *     {@link NumParamResponse }
     *     
     */
    public void setNumParam(NumParamResponse value) {
        this.numParam = value;
    }

}
