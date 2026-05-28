
package com.client.lib.ericsson.ws_cil_5.contractserviceparametersread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour numParamsListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="numParamsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="prmNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="prmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="prmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prmDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="complexNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="complexLevel" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="siblingNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="parentNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="requestId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dataType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="multValues" type="{http://ericsson.com/services/ws_CIL_5/contractserviceparametersread}multValuesResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "numParamsListpartResponse", propOrder = {

})
@XmlRootElement(name = "numParamsListpartResponse")
public class NumParamsListpartResponse {

    protected Long prmNo;
    protected Long prmId;
    protected String prmIdPub;
    protected String prmDes;
    protected String type;
    protected Long complexNo;
    protected Long complexLevel;
    protected Long siblingNo;
    protected Long parentNo;
    protected Long requestId;
    protected String dataType;
    protected MultValuesResponse multValues;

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
     * Obtient la valeur de la propri�t� prmId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPrmId() {
        return prmId;
    }

    /**
     * D�finit la valeur de la propri�t� prmId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPrmId(Long value) {
        this.prmId = value;
    }

    /**
     * Obtient la valeur de la propri�t� prmIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrmIdPub() {
        return prmIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� prmIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrmIdPub(String value) {
        this.prmIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� prmDes.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrmDes() {
        return prmDes;
    }

    /**
     * D�finit la valeur de la propri�t� prmDes.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrmDes(String value) {
        this.prmDes = value;
    }

    /**
     * Obtient la valeur de la propri�t� type.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * D�finit la valeur de la propri�t� type.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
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
     * Obtient la valeur de la propri�t� requestId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRequestId() {
        return requestId;
    }

    /**
     * D�finit la valeur de la propri�t� requestId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRequestId(Long value) {
        this.requestId = value;
    }

    /**
     * Obtient la valeur de la propri�t� dataType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDataType() {
        return dataType;
    }

    /**
     * D�finit la valeur de la propri�t� dataType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDataType(String value) {
        this.dataType = value;
    }

    /**
     * Obtient la valeur de la propri�t� multValues.
     * 
     * @return
     *     possible object is
     *     {@link MultValuesResponse }
     *     
     */
    public MultValuesResponse getMultValues() {
        return multValues;
    }

    /**
     * D�finit la valeur de la propri�t� multValues.
     * 
     * @param value
     *     allowed object is
     *     {@link MultValuesResponse }
     *     
     */
    public void setMultValues(MultValuesResponse value) {
        this.multValues = value;
    }

}
