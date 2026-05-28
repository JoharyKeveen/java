
package com.client.lib.ericsson.ws_cil_5.contractserviceparametersread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour multValuesListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="multValuesListpartResponse">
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
@XmlType(name = "multValuesListpartResponse", propOrder = {

})
@XmlRootElement(name = "multValuesListpartResponse")
public class MultValuesListpartResponse {

    protected String value;
    protected String valuePub;
    protected String valueDes;
    protected Long valueSeqno;

    /**
     * Obtient la valeur de la propri�t� value.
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
     * D�finit la valeur de la propri�t� value.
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
     * Obtient la valeur de la propri�t� valuePub.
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
     * D�finit la valeur de la propri�t� valuePub.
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
     * Obtient la valeur de la propri�t� valueDes.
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
     * D�finit la valeur de la propri�t� valueDes.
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
     * Obtient la valeur de la propri�t� valueSeqno.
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
     * D�finit la valeur de la propri�t� valueSeqno.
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
