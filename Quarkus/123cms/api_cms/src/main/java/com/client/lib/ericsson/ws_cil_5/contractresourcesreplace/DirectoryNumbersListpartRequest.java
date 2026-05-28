
package com.client.lib.ericsson.ws_cil_5.contractresourcesreplace;

import java.math.BigInteger;
import javax.xml.bind.annotation.*;


/**
 * <p>Classe Java pour directoryNumbersListpartRequest complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="directoryNumbersListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="oldDirnum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="oldLowerExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="oldUpperExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dirnumTo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="mode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="npcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="mainDirnum" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="dirnumOnBill" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="localPrefixLen" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="hmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hmcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dnType" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="retention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="lowerExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="upperExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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

    @XmlElement(required = true)
    protected String oldDirnum;
    protected String oldLowerExt;
    protected String oldUpperExt;
    protected Long dnId;
    protected String dirnumTo;
    protected String mode;
    protected Long npcode;
    protected String npcodePub;
    protected Boolean mainDirnum;
    protected Boolean dirnumOnBill;
    protected Long bccode;
    protected BigInteger localPrefixLen;
    protected Long hmcode;
    protected String hmcodePub;
    protected BigInteger dnType;
    protected BigInteger retention;
    protected String lowerExt;
    protected String upperExt;
    protected Long portingRequestId;

    /**
     * Obtient la valeur de la propriété oldDirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldDirnum() {
        return oldDirnum;
    }

    /**
     * Définit la valeur de la propriété oldDirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldDirnum(String value) {
        this.oldDirnum = value;
    }

    /**
     * Obtient la valeur de la propriété oldLowerExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldLowerExt() {
        return oldLowerExt;
    }

    /**
     * Définit la valeur de la propriété oldLowerExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldLowerExt(String value) {
        this.oldLowerExt = value;
    }

    /**
     * Obtient la valeur de la propriété oldUpperExt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldUpperExt() {
        return oldUpperExt;
    }

    /**
     * Définit la valeur de la propriété oldUpperExt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldUpperExt(String value) {
        this.oldUpperExt = value;
    }

    /**
     * Obtient la valeur de la propriété dnId.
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
     * Définit la valeur de la propriété dnId.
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
     * Obtient la valeur de la propriété dirnumTo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirnumTo() {
        return dirnumTo;
    }

    /**
     * Définit la valeur de la propriété dirnumTo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnumTo(String value) {
        this.dirnumTo = value;
    }

    /**
     * Obtient la valeur de la propriété mode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMode() {
        return mode;
    }

    /**
     * Définit la valeur de la propriété mode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMode(String value) {
        this.mode = value;
    }

    /**
     * Obtient la valeur de la propriété npcode.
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
     * Définit la valeur de la propriété npcode.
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
     * Obtient la valeur de la propriété npcodePub.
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
     * Définit la valeur de la propriété npcodePub.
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
     * Obtient la valeur de la propriété mainDirnum.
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
     * Définit la valeur de la propriété mainDirnum.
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
     * Obtient la valeur de la propriété dirnumOnBill.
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
     * Définit la valeur de la propriété dirnumOnBill.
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
     * Obtient la valeur de la propriété bccode.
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
     * Définit la valeur de la propriété bccode.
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
     * Obtient la valeur de la propriété localPrefixLen.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getLocalPrefixLen() {
        return localPrefixLen;
    }

    /**
     * Définit la valeur de la propriété localPrefixLen.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setLocalPrefixLen(BigInteger value) {
        this.localPrefixLen = value;
    }

    /**
     * Obtient la valeur de la propriété hmcode.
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
     * Définit la valeur de la propriété hmcode.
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
     * Obtient la valeur de la propriété hmcodePub.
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
     * Définit la valeur de la propriété hmcodePub.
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
     * Obtient la valeur de la propriété dnType.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getDnType() {
        return dnType;
    }

    /**
     * Définit la valeur de la propriété dnType.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setDnType(BigInteger value) {
        this.dnType = value;
    }

    /**
     * Obtient la valeur de la propriété retention.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRetention() {
        return retention;
    }

    /**
     * Définit la valeur de la propriété retention.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRetention(BigInteger value) {
        this.retention = value;
    }

    /**
     * Obtient la valeur de la propriété lowerExt.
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
     * Définit la valeur de la propriété lowerExt.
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
     * Obtient la valeur de la propriété upperExt.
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
     * Définit la valeur de la propriété upperExt.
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
     * Obtient la valeur de la propriété portingRequestId.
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
     * Définit la valeur de la propriété portingRequestId.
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
