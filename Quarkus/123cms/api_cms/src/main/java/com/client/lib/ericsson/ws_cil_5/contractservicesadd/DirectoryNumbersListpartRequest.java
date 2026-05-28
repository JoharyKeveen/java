//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.29 � 04:32:39 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractservicesadd;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour directoryNumbersListpartRequest complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="directoryNumbersListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="dnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="mainDirnum" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="dirnumOnBill" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="lowerExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="upperExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="hmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hmcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dnType" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="linkedPublicDnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="vpnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="vpnIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="extResourceTypeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="portingRequestId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "directoryNumbersListpartRequest", propOrder = {

})
@XmlRootElement(name = "directoryNumbersListpartRequest")
public class DirectoryNumbersListpartRequest {

    protected Long dnId;
    protected Boolean mainDirnum;
    protected Boolean dirnumOnBill;
    protected Long bccode;
    protected String lowerExt;
    protected String upperExt;
    protected Long hmcode;
    protected String hmcodePub;
    protected Long dnType;
    protected Long npcode;
    protected String npcodePub;
    protected Long linkedPublicDnId;
    protected Long vpnId;
    protected String vpnIdPub;
    protected String extResourceTypeCode;
    protected Long portingRequestId;

    /**
     * Obtient la valeur de la propri�t� dnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDnId() {
        return dnId;
    }

    /**
     * D�finit la valeur de la propri�t� dnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDnId(Long value) {
        this.dnId = value;
    }

    /**
     * Obtient la valeur de la propri�t� mainDirnum.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isMainDirnum() {
        return mainDirnum;
    }

    /**
     * D�finit la valeur de la propri�t� mainDirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setMainDirnum(Boolean value) {
        this.mainDirnum = value;
    }

    /**
     * Obtient la valeur de la propri�t� dirnumOnBill.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isDirnumOnBill() {
        return dirnumOnBill;
    }

    /**
     * D�finit la valeur de la propri�t� dirnumOnBill.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setDirnumOnBill(Boolean value) {
        this.dirnumOnBill = value;
    }

    /**
     * Obtient la valeur de la propri�t� bccode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBccode() {
        return bccode;
    }

    /**
     * D�finit la valeur de la propri�t� bccode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBccode(Long value) {
        this.bccode = value;
    }

    /**
     * Obtient la valeur de la propri�t� lowerExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLowerExt() {
        return lowerExt;
    }

    /**
     * D�finit la valeur de la propri�t� lowerExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLowerExt(String value) {
        this.lowerExt = value;
    }

    /**
     * Obtient la valeur de la propri�t� upperExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUpperExt() {
        return upperExt;
    }

    /**
     * D�finit la valeur de la propri�t� upperExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUpperExt(String value) {
        this.upperExt = value;
    }

    /**
     * Obtient la valeur de la propri�t� hmcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHmcode() {
        return hmcode;
    }

    /**
     * D�finit la valeur de la propri�t� hmcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHmcode(Long value) {
        this.hmcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� hmcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHmcodePub() {
        return hmcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� hmcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHmcodePub(String value) {
        this.hmcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnType.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDnType() {
        return dnType;
    }

    /**
     * D�finit la valeur de la propri�t� dnType.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDnType(Long value) {
        this.dnType = value;
    }

    /**
     * Obtient la valeur de la propri�t� npcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNpcode() {
        return npcode;
    }

    /**
     * D�finit la valeur de la propri�t� npcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNpcode(Long value) {
        this.npcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� npcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNpcodePub() {
        return npcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� npcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNpcodePub(String value) {
        this.npcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� linkedPublicDnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getLinkedPublicDnId() {
        return linkedPublicDnId;
    }

    /**
     * D�finit la valeur de la propri�t� linkedPublicDnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setLinkedPublicDnId(Long value) {
        this.linkedPublicDnId = value;
    }

    /**
     * Obtient la valeur de la propri�t� vpnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getVpnId() {
        return vpnId;
    }

    /**
     * D�finit la valeur de la propri�t� vpnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setVpnId(Long value) {
        this.vpnId = value;
    }

    /**
     * Obtient la valeur de la propri�t� vpnIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVpnIdPub() {
        return vpnIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� vpnIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVpnIdPub(String value) {
        this.vpnIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� extResourceTypeCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtResourceTypeCode() {
        return extResourceTypeCode;
    }

    /**
     * D�finit la valeur de la propri�t� extResourceTypeCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtResourceTypeCode(String value) {
        this.extResourceTypeCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� portingRequestId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPortingRequestId() {
        return portingRequestId;
    }

    /**
     * D�finit la valeur de la propri�t� portingRequestId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPortingRequestId(Long value) {
        this.portingRequestId = value;
    }

}
