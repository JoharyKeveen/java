//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 04:36:16 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractcreate;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.xml.bind.annotation.*;


/**
 * <p>Classe Java pour paramValuesListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="paramValuesListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cosAction" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="prmNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="complexNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="complexLevel" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="siblingNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="parentNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="targetParamValues" type="{http://ericsson.com/services/ws_CIL_5/contractcreate}targetParamValuesRequest" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "paramValuesListpartRequest", propOrder = {

})
@XmlRootElement(name = "paramValuesListpartRequest")
public class ParamValuesListpartRequest {

    @XmlElement(required = true)
    protected String cosAction;
    protected Long prmNo;
    protected Long complexNo;
    protected Long complexLevel;
    protected Long siblingNo;
    protected Long parentNo;
    protected TargetParamValuesRequest targetParamValues;

    /**
     * Obtient la valeur de la propri�t� cosAction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCosAction() {
        return cosAction;
    }

    /**
     * D�finit la valeur de la propri�t� cosAction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCosAction(String value) {
        this.cosAction = value;
    }

    /**
     * Obtient la valeur de la propri�t� prmNo.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPrmNo() {
        return prmNo;
    }

    /**
     * D�finit la valeur de la propri�t� prmNo.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPrmNo(Long value) {
        this.prmNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� complexNo.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getComplexNo() {
        return complexNo;
    }

    /**
     * D�finit la valeur de la propri�t� complexNo.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setComplexNo(Long value) {
        this.complexNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� complexLevel.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getComplexLevel() {
        return complexLevel;
    }

    /**
     * D�finit la valeur de la propri�t� complexLevel.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setComplexLevel(Long value) {
        this.complexLevel = value;
    }

    /**
     * Obtient la valeur de la propri�t� siblingNo.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSiblingNo() {
        return siblingNo;
    }

    /**
     * D�finit la valeur de la propri�t� siblingNo.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSiblingNo(Long value) {
        this.siblingNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� parentNo.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getParentNo() {
        return parentNo;
    }

    /**
     * D�finit la valeur de la propri�t� parentNo.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setParentNo(Long value) {
        this.parentNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� targetParamValues.
     * 
     * @return
     *     possible object is
     *     {@link TargetParamValuesRequest }
     *     
     */
    public TargetParamValuesRequest getTargetParamValues() {
        return targetParamValues;
    }

    /**
     * D�finit la valeur de la propri�t� targetParamValues.
     * 
     * @param value
     *     allowed object is
     *     {@link TargetParamValuesRequest }
     *     
     */
    public void setTargetParamValues(TargetParamValuesRequest value) {
        this.targetParamValues = value;
    }

}
