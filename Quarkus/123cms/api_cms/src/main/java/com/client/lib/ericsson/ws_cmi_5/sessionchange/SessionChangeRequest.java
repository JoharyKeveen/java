//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.10.08 � 08:49:10 AM EAT 
//


package com.client.lib.ericsson.ws_cmi_5.sessionchange;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour sessionChangeRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="sessionChangeRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="values" type="{http://ericsson.com/services/ws_CMI_5/sessionchange}valuesRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sessionChangeRequest", propOrder = {

})
@XmlRootElement(name = "sessionChangeRequest")
public class SessionChangeRequest {

    protected ValuesRequest values;

    /**
     * Obtient la valeur de la propri�t� values.
     * 
     * @return
     *     possible object is
     *     {@link ValuesRequest }
     *     
     */
    public ValuesRequest getValues() {
        return values;
    }

    /**
     * D�finit la valeur de la propri�t� values.
     * 
     * @param value
     *     allowed object is
     *     {@link ValuesRequest }
     *     
     */
    public void setValues(ValuesRequest value) {
        this.values = value;
    }

}
