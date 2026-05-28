//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 04:36:16 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour inputAttributes complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extServiceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="extServiceIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="templId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="paramValues" type="{http://ericsson.com/services/ws_CIL_5/contractserviceparameterswrite}paramValuesRequest" minOccurs="0"/>
 *         &lt;element name="instanceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="instanceIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requestIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="effectiveDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {

    protected Long spcode;
    protected String spcodePub;
    protected Long sncode;
    protected String sncodePub;
    protected Long extServiceId;
    protected String extServiceIdPub;
    protected long profileId;
    protected Long templId;
    protected ParamValuesRequest paramValues;
    protected Long instanceId;
    protected String instanceIdPub;
    protected String requestIdPub;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar effectiveDate;
    protected Long coId;
    protected String coIdPub;

    /**
     * Obtient la valeur de la propri�t� spcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSpcode() {
        return spcode;
    }

    /**
     * D�finit la valeur de la propri�t� spcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSpcode(Long value) {
        this.spcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� spcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpcodePub() {
        return spcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� spcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodePub(String value) {
        this.spcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� sncode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSncode() {
        return sncode;
    }

    /**
     * D�finit la valeur de la propri�t� sncode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSncode(Long value) {
        this.sncode = value;
    }

    /**
     * Obtient la valeur de la propri�t� sncodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSncodePub() {
        return sncodePub;
    }

    /**
     * D�finit la valeur de la propri�t� sncodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSncodePub(String value) {
        this.sncodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� extServiceId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getExtServiceId() {
        return extServiceId;
    }

    /**
     * D�finit la valeur de la propri�t� extServiceId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setExtServiceId(Long value) {
        this.extServiceId = value;
    }

    /**
     * Obtient la valeur de la propri�t� extServiceIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtServiceIdPub() {
        return extServiceIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� extServiceIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtServiceIdPub(String value) {
        this.extServiceIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� profileId.
     * 
     */
    public long getProfileId() {
        return profileId;
    }

    /**
     * D�finit la valeur de la propri�t� profileId.
     * 
     */
    public void setProfileId(long value) {
        this.profileId = value;
    }

    /**
     * Obtient la valeur de la propri�t� templId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTemplId() {
        return templId;
    }

    /**
     * D�finit la valeur de la propri�t� templId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTemplId(Long value) {
        this.templId = value;
    }

    /**
     * Obtient la valeur de la propri�t� paramValues.
     * 
     * @return
     *     possible object is
     *     {@link ParamValuesRequest }
     *     
     */
    public ParamValuesRequest getParamValues() {
        return paramValues;
    }

    /**
     * D�finit la valeur de la propri�t� paramValues.
     * 
     * @param value
     *     allowed object is
     *     {@link ParamValuesRequest }
     *     
     */
    public void setParamValues(ParamValuesRequest value) {
        this.paramValues = value;
    }

    /**
     * Obtient la valeur de la propri�t� instanceId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getInstanceId() {
        return instanceId;
    }

    /**
     * D�finit la valeur de la propri�t� instanceId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setInstanceId(Long value) {
        this.instanceId = value;
    }

    /**
     * Obtient la valeur de la propri�t� instanceIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstanceIdPub() {
        return instanceIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� instanceIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstanceIdPub(String value) {
        this.instanceIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� requestIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRequestIdPub() {
        return requestIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� requestIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRequestIdPub(String value) {
        this.requestIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� effectiveDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * D�finit la valeur de la propri�t� effectiveDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEffectiveDate(XMLGregorianCalendar value) {
        this.effectiveDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� coId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoId() {
        return coId;
    }

    /**
     * D�finit la valeur de la propri�t� coId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoId(Long value) {
        this.coId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoIdPub() {
        return coIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� coIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoIdPub(String value) {
        this.coIdPub = value;
    }

}
