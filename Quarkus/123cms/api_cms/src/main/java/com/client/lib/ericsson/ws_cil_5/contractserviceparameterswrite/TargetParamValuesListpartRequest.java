//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 04:36:16 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour targetParamValuesListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="targetParamValuesListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="targetSiblingNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="multValues" type="{http://ericsson.com/services/ws_CIL_5/contractserviceparameterswrite}multValuesRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "targetParamValuesListpartRequest", propOrder = {

})
@XmlRootElement(name = "targetParamValuesListpartRequest")
public class TargetParamValuesListpartRequest {

    protected Long targetSiblingNo;
    protected MultValuesRequest multValues;

    /**
     * Obtient la valeur de la propri�t� targetSiblingNo.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTargetSiblingNo() {
        return targetSiblingNo;
    }

    /**
     * D�finit la valeur de la propri�t� targetSiblingNo.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTargetSiblingNo(Long value) {
        this.targetSiblingNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� multValues.
     * 
     * @return
     *     possible object is
     *     {@link MultValuesRequest }
     *     
     */
    public MultValuesRequest getMultValues() {
        return multValues;
    }

    /**
     * D�finit la valeur de la propri�t� multValues.
     * 
     * @param value
     *     allowed object is
     *     {@link MultValuesRequest }
     *     
     */
    public void setMultValues(MultValuesRequest value) {
        this.multValues = value;
    }

}
