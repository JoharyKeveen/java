//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 02:26:20 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceswrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour cugMembershipsListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="cugMembershipsListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cugId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="basicservicegroupassigments" type="{http://ericsson.com/services/ws_CIL_5/contractserviceswrite}basicservicegroupassigmentsRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "cugMembershipsListpartRequest", propOrder = {

})
@XmlRootElement(name = "cugMembershipsListpartRequest")
public class CugMembershipsListpartRequest {

    protected Long cugId;
    protected BasicservicegroupassigmentsRequest basicservicegroupassigments;

    /**
     * Obtient la valeur de la propri�t� cugId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCugId() {
        return cugId;
    }

    /**
     * D�finit la valeur de la propri�t� cugId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCugId(Long value) {
        this.cugId = value;
    }

    /**
     * Obtient la valeur de la propri�t� basicservicegroupassigments.
     * 
     * @return
     *     possible object is
     *     {@link BasicservicegroupassigmentsRequest }
     *     
     */
    public BasicservicegroupassigmentsRequest getBasicservicegroupassigments() {
        return basicservicegroupassigments;
    }

    /**
     * D�finit la valeur de la propri�t� basicservicegroupassigments.
     * 
     * @param value
     *     allowed object is
     *     {@link BasicservicegroupassigmentsRequest }
     *     
     */
    public void setBasicservicegroupassigments(BasicservicegroupassigmentsRequest value) {
        this.basicservicegroupassigments = value;
    }

}
