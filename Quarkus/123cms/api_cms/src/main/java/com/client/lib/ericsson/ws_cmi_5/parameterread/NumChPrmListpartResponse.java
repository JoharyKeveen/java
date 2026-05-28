package com.client.lib.ericsson.ws_cmi_5.parameterread;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for numChPrmListpartResponse complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="numChPrmListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="chPrmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="chPrmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="chPrmDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "numChPrmListpartResponse", propOrder = {

})
@XmlRootElement(name = "numChPrmListpartResponse")
public class NumChPrmListpartResponse {

    protected Long chPrmId;
    protected String chPrmIdPub;
    protected String chPrmDes;

    /**
     * Gets the value of the chPrmId property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getChPrmId() {
        return chPrmId;
    }

    /**
     * Sets the value of the chPrmId property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setChPrmId(Long value) {
        this.chPrmId = value;
    }

    /**
     * Gets the value of the chPrmIdPub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getChPrmIdPub() {
        return chPrmIdPub;
    }

    /**
     * Sets the value of the chPrmIdPub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setChPrmIdPub(String value) {
        this.chPrmIdPub = value;
    }

    /**
     * Gets the value of the chPrmDes property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getChPrmDes() {
        return chPrmDes;
    }

    /**
     * Sets the value of the chPrmDes property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setChPrmDes(String value) {
        this.chPrmDes = value;
    }

}
