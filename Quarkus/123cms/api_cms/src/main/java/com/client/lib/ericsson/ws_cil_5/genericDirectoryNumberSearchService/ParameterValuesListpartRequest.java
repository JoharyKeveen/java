
package com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour parameterValuesListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="parameterValuesListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="prmValueString" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prmNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="resourceLike" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "parameterValuesListpartRequest", propOrder = {

})
public class ParameterValuesListpartRequest {

    protected String prmValueString;
    protected Long prmNo;
    protected String resourceLike;

    /**
     * Obtient la valeur de la propri�t� prmValueString.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrmValueString() {
        return prmValueString;
    }

    /**
     * D�finit la valeur de la propri�t� prmValueString.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrmValueString(String value) {
        this.prmValueString = value;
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
     * Obtient la valeur de la propri�t� resourceLike.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResourceLike() {
        return resourceLike;
    }

    /**
     * D�finit la valeur de la propri�t� resourceLike.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResourceLike(String value) {
        this.resourceLike = value;
    }

}
