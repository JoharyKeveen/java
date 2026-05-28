package com.client.lib.ericsson.ws_cmi_5.parameterread;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for nValuesListpartResponse complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="nValuesListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="value" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="valuePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="valueDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="valueSeqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "nValuesListpartResponse", propOrder = {

})
@XmlRootElement(name = "nValuesListpartResponse")
public class NValuesListpartResponse {

    protected String value;
    protected String valuePub;
    protected String valueDes;
    protected Long valueSeqno;

    /**
     * Gets the value of the value property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getValue() {
        return value;
    }

    /**
     * Sets the value of the value property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Gets the value of the valuePub property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getValuePub() {
        return valuePub;
    }

    /**
     * Sets the value of the valuePub property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setValuePub(String value) {
        this.valuePub = value;
    }

    /**
     * Gets the value of the valueDes property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getValueDes() {
        return valueDes;
    }

    /**
     * Sets the value of the valueDes property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setValueDes(String value) {
        this.valueDes = value;
    }

    /**
     * Gets the value of the valueSeqno property.
     *
     * @return
     *     possible object is
     *     {@link Long }
     *
     */
    public Long getValueSeqno() {
        return valueSeqno;
    }

    /**
     * Sets the value of the valueSeqno property.
     *
     * @param value
     *     allowed object is
     *     {@link Long }
     *
     */
    public void setValueSeqno(Long value) {
        this.valueSeqno = value;
    }

}

