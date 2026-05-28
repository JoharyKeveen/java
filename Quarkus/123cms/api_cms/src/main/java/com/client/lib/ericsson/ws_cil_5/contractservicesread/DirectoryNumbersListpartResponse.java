//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.8-b130911.1802 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2016.09.30 � 02:01:02 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractservicesread;

import java.math.BigInteger;
import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java pour directoryNumbersListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="directoryNumbersListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dirnumAdditionalFlag" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="preDirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="preDnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coscDnStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coscPendingDnStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="externalFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="lowerExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="upperExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dnbStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pendingDnbStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="mainDirnum" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="dirnumOnBill" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pendingBccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dnActivationDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="dnDeactivationDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="coscDnNp" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coscDnNpPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coscLinkedPublicDirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coscLinkedPublicDnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coscLinkedPublicDirnumNp" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coscLinkedPublicDirnumNpPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="vpnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="vpnIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "directoryNumbersListpartResponse", propOrder = {

})
@XmlRootElement(name = "directoryNumbersListpartResponse")
public class DirectoryNumbersListpartResponse {

    protected String dirnum;
    protected Long dnId;
    protected String dirnumAdditionalFlag;
    protected String preDirnum;
    protected Long preDnId;
    protected String coscDnStatus;
    protected String coscPendingDnStatus;
    protected Boolean externalFlag;
    protected String lowerExt;
    protected String upperExt;
    protected String dnbStatus;
    protected String pendingDnbStatus;
    protected Boolean mainDirnum;
    protected Boolean dirnumOnBill;
    protected Long bccode;
    protected Long pendingBccode;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar dnActivationDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar dnDeactivationDate;
    protected Long coscDnNp;
    protected String coscDnNpPub;
    protected String coscLinkedPublicDirnum;
    protected Long coscLinkedPublicDnId;
    protected Long coscLinkedPublicDirnumNp;
    protected String coscLinkedPublicDirnumNpPub;
    protected Long vpnId;
    protected String vpnIdPub;
    protected BigInteger csStatus;

    /**
     * Obtient la valeur de la propri�t� dirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirnum() {
        return dirnum;
    }

    /**
     * D�finit la valeur de la propri�t� dirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnum(String value) {
        this.dirnum = value;
    }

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
     * Obtient la valeur de la propri�t� dirnumAdditionalFlag.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirnumAdditionalFlag() {
        return dirnumAdditionalFlag;
    }

    /**
     * D�finit la valeur de la propri�t� dirnumAdditionalFlag.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnumAdditionalFlag(String value) {
        this.dirnumAdditionalFlag = value;
    }

    /**
     * Obtient la valeur de la propri�t� preDirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPreDirnum() {
        return preDirnum;
    }

    /**
     * D�finit la valeur de la propri�t� preDirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPreDirnum(String value) {
        this.preDirnum = value;
    }

    /**
     * Obtient la valeur de la propri�t� preDnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPreDnId() {
        return preDnId;
    }

    /**
     * D�finit la valeur de la propri�t� preDnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPreDnId(Long value) {
        this.preDnId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscDnStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoscDnStatus() {
        return coscDnStatus;
    }

    /**
     * D�finit la valeur de la propri�t� coscDnStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoscDnStatus(String value) {
        this.coscDnStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscPendingDnStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoscPendingDnStatus() {
        return coscPendingDnStatus;
    }

    /**
     * D�finit la valeur de la propri�t� coscPendingDnStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoscPendingDnStatus(String value) {
        this.coscPendingDnStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� externalFlag.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isExternalFlag() {
        return externalFlag;
    }

    /**
     * D�finit la valeur de la propri�t� externalFlag.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setExternalFlag(Boolean value) {
        this.externalFlag = value;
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
     * Obtient la valeur de la propri�t� dnbStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDnbStatus() {
        return dnbStatus;
    }

    /**
     * D�finit la valeur de la propri�t� dnbStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDnbStatus(String value) {
        this.dnbStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� pendingDnbStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPendingDnbStatus() {
        return pendingDnbStatus;
    }

    /**
     * D�finit la valeur de la propri�t� pendingDnbStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPendingDnbStatus(String value) {
        this.pendingDnbStatus = value;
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
     * Obtient la valeur de la propri�t� pendingBccode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPendingBccode() {
        return pendingBccode;
    }

    /**
     * D�finit la valeur de la propri�t� pendingBccode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPendingBccode(Long value) {
        this.pendingBccode = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnActivationDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDnActivationDate() {
        return dnActivationDate;
    }

    /**
     * D�finit la valeur de la propri�t� dnActivationDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDnActivationDate(XMLGregorianCalendar value) {
        this.dnActivationDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnDeactivationDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDnDeactivationDate() {
        return dnDeactivationDate;
    }

    /**
     * D�finit la valeur de la propri�t� dnDeactivationDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDnDeactivationDate(XMLGregorianCalendar value) {
        this.dnDeactivationDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscDnNp.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoscDnNp() {
        return coscDnNp;
    }

    /**
     * D�finit la valeur de la propri�t� coscDnNp.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoscDnNp(Long value) {
        this.coscDnNp = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscDnNpPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoscDnNpPub() {
        return coscDnNpPub;
    }

    /**
     * D�finit la valeur de la propri�t� coscDnNpPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoscDnNpPub(String value) {
        this.coscDnNpPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscLinkedPublicDirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoscLinkedPublicDirnum() {
        return coscLinkedPublicDirnum;
    }

    /**
     * D�finit la valeur de la propri�t� coscLinkedPublicDirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoscLinkedPublicDirnum(String value) {
        this.coscLinkedPublicDirnum = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscLinkedPublicDnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoscLinkedPublicDnId() {
        return coscLinkedPublicDnId;
    }

    /**
     * D�finit la valeur de la propri�t� coscLinkedPublicDnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoscLinkedPublicDnId(Long value) {
        this.coscLinkedPublicDnId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscLinkedPublicDirnumNp.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoscLinkedPublicDirnumNp() {
        return coscLinkedPublicDirnumNp;
    }

    /**
     * D�finit la valeur de la propri�t� coscLinkedPublicDirnumNp.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoscLinkedPublicDirnumNp(Long value) {
        this.coscLinkedPublicDirnumNp = value;
    }

    /**
     * Obtient la valeur de la propri�t� coscLinkedPublicDirnumNpPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoscLinkedPublicDirnumNpPub() {
        return coscLinkedPublicDirnumNpPub;
    }

    /**
     * D�finit la valeur de la propri�t� coscLinkedPublicDirnumNpPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoscLinkedPublicDirnumNpPub(String value) {
        this.coscLinkedPublicDirnumNpPub = value;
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
     * Obtient la valeur de la propri�t� csStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCsStatus() {
        return csStatus;
    }

    /**
     * D�finit la valeur de la propri�t� csStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCsStatus(BigInteger value) {
        this.csStatus = value;
    }

}
