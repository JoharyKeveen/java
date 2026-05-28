//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 02:26:20 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceswrite;

import javax.xml.bind.annotation.*;


/**
 * <p>Classe Java pour basicservicegroupassigmentsListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="basicservicegroupassigmentsListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="bsgAction" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="bsgId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "basicservicegroupassigmentsListpartRequest", propOrder = {

})
@XmlRootElement(name = "basicservicegroupassigmentsListpartRequest")
public class BasicservicegroupassigmentsListpartRequest {

    @XmlElement(required = true)
    protected String bsgAction;
    protected Long bsgId;

    /**
     * Obtient la valeur de la propri�t� bsgAction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBsgAction() {
        return bsgAction;
    }

    /**
     * D�finit la valeur de la propri�t� bsgAction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBsgAction(String value) {
        this.bsgAction = value;
    }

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

}
