
package com.client.lib.ericsson.ws_cmi_5.promotionpackagesread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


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
 *         &lt;element name="cpEffectiveDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="ppPurpose" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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

    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar cpEffectiveDate;
    protected Long ppPurpose;

    /**
     * Gets the value of the cpEffectiveDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCpEffectiveDate() {
        return cpEffectiveDate;
    }

    /**
     * Sets the value of the cpEffectiveDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCpEffectiveDate(XMLGregorianCalendar value) {
        this.cpEffectiveDate = value;
    }

    /**
     * Gets the value of the ppPurpose property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPpPurpose() {
        return ppPurpose;
    }

    /**
     * Sets the value of the ppPurpose property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPpPurpose(Long value) {
        this.ppPurpose = value;
    }

}
