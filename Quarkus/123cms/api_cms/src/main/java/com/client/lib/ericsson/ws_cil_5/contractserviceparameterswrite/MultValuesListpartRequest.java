//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 04:36:16 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour multValuesListpartRequest complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="multValuesListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="valueSeqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="value" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="valuePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="valueDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="validFrom" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "multValuesListpartRequest", propOrder = {

})
@XmlRootElement(name = "multValuesListpartRequest")
public class MultValuesListpartRequest {

    protected Long valueSeqno;
    protected String value;
    protected String valuePub;
    protected String valueDes;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar validFrom;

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
     * Obtient la valeur de la propri�t� validFrom.
     *
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *
     */
    public XMLGregorianCalendar getValidFrom() {
        return validFrom;
    }

    /**
     * D�finit la valeur de la propri�t� validFrom.
     *
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *
     */
    public void setValidFrom(XMLGregorianCalendar value) {
        this.validFrom = value;
    }

}
