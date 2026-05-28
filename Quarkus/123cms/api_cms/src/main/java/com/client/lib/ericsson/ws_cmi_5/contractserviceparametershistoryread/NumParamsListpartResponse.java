
package com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for numParamsListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="numParamsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="prmNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="prmSeqno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="prmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="prmIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prmDes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="complexNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="complexLevel" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="siblingNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="parentNo" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dataType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="multValues" type="{http://ericsson.com/services/ws_CMI_5/contractserviceparametershistoryread}multValuesResponse" minOccurs="0"/>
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
    protected Long prmSeqno;
    protected Long prmId;
    protected String prmIdPub;
    protected String prmDes;
    protected String type;
    protected Long complexNo;
    protected Long complexLevel;
    protected Long siblingNo;
    protected Long parentNo;
    protected String dataType;
    protected MultValuesResponse multValues;

    /**
     * Gets the value of the prmNo property.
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
     * Sets the value of the prmNo property.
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
     * Gets the value of the prmSeqno property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPrmSeqno() {
        return prmSeqno;
    }

    /**
     * Sets the value of the prmSeqno property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPrmSeqno(Long value) {
        this.prmSeqno = value;
    }

    /**
     * Gets the value of the prmId property.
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
     * Sets the value of the prmId property.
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
     * Gets the value of the prmIdPub property.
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
     * Sets the value of the prmIdPub property.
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
     * Gets the value of the prmDes property.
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
     * Sets the value of the prmDes property.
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
     * Gets the value of the type property.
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
     * Sets the value of the type property.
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
     * Gets the value of the complexNo property.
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
     * Sets the value of the complexNo property.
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
     * Gets the value of the complexLevel property.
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
     * Sets the value of the complexLevel property.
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
     * Gets the value of the siblingNo property.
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
     * Sets the value of the siblingNo property.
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
     * Gets the value of the parentNo property.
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
     * Sets the value of the parentNo property.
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
     * Gets the value of the dataType property.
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
     * Sets the value of the dataType property.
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
     * Gets the value of the multValues property.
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
     * Sets the value of the multValues property.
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
