//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.30 � 02:01:02 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractservicesread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour basicservicegroupassigmentsListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="basicservicegroupassigmentsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="bsgId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bsgDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "basicservicegroupassigmentsListpartResponse", propOrder = {

})
@XmlRootElement(name = "basicservicegroupassigmentsListpartResponse")
public class BasicservicegroupassigmentsListpartResponse {

    protected Long bsgId;
    protected String bsgDes;

    /**
     * Obtient la valeur de la propri�t� bsgId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBsgId() {
        return bsgId;
    }

    /**
     * D�finit la valeur de la propri�t� bsgId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBsgId(Long value) {
        this.bsgId = value;
    }

    /**
     * Obtient la valeur de la propri�t� bsgDes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBsgDes() {
        return bsgDes;
    }

    /**
     * D�finit la valeur de la propri�t� bsgDes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBsgDes(String value) {
        this.bsgDes = value;
    }

}
