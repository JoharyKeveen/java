
package api.cms.domain.AllowedRateplansRead;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * &lt;p&gt;Classe Java pour inputAttributes complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="inputAttributes"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="contractTypeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="contractTypeIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sccodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="plcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="prgCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="customerLevelCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="validDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="vpnOwnerContract" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="cugOwnerContract" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="srvProviderInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="fuServiceRelated" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="submId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="submIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="paymentMethodInd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {

    protected Long contractTypeId;
    protected String contractTypeIdPub;
    protected Long sccode;
    protected String sccodePub;
    protected Long plcode;
    protected String plcodePub;
    protected String prgCode;
    protected String customerLevelCode;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar validDate;
    protected Boolean vpnOwnerContract;
    protected Boolean cugOwnerContract;
    protected Boolean srvProviderInd;
    protected String fuServiceRelated;
    protected Long rpcode;
    protected String rpcodePub;
    protected Long csId;
    protected String csIdPub;
    protected Long submId;
    protected String submIdPub;
    protected Long coId;
    protected String coIdPub;
    protected String paymentMethodInd;

    /**
     * Obtient la valeur de la propri�t� contractTypeId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getContractTypeId() {
        return contractTypeId;
    }

    /**
     * D�finit la valeur de la propri�t� contractTypeId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setContractTypeId(Long value) {
        this.contractTypeId = value;
    }

    /**
     * Obtient la valeur de la propri�t� contractTypeIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContractTypeIdPub() {
        return contractTypeIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� contractTypeIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContractTypeIdPub(String value) {
        this.contractTypeIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� sccode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSccode() {
        return sccode;
    }

    /**
     * D�finit la valeur de la propri�t� sccode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSccode(Long value) {
        this.sccode = value;
    }

    /**
     * Obtient la valeur de la propri�t� sccodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSccodePub() {
        return sccodePub;
    }

    /**
     * D�finit la valeur de la propri�t� sccodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSccodePub(String value) {
        this.sccodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� plcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPlcode() {
        return plcode;
    }

    /**
     * D�finit la valeur de la propri�t� plcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPlcode(Long value) {
        this.plcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� plcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlcodePub() {
        return plcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� plcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlcodePub(String value) {
        this.plcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� prgCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrgCode() {
        return prgCode;
    }

    /**
     * D�finit la valeur de la propri�t� prgCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrgCode(String value) {
        this.prgCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� customerLevelCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerLevelCode() {
        return customerLevelCode;
    }

    /**
     * D�finit la valeur de la propri�t� customerLevelCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerLevelCode(String value) {
        this.customerLevelCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� validDate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getValidDate() {
        return validDate;
    }

    /**
     * D�finit la valeur de la propri�t� validDate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setValidDate(XMLGregorianCalendar value) {
        this.validDate = value;
    }

    /**
     * Obtient la valeur de la propri�t� vpnOwnerContract.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isVpnOwnerContract() {
        return vpnOwnerContract;
    }

    /**
     * D�finit la valeur de la propri�t� vpnOwnerContract.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setVpnOwnerContract(Boolean value) {
        this.vpnOwnerContract = value;
    }

    /**
     * Obtient la valeur de la propri�t� cugOwnerContract.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCugOwnerContract() {
        return cugOwnerContract;
    }

    /**
     * D�finit la valeur de la propri�t� cugOwnerContract.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCugOwnerContract(Boolean value) {
        this.cugOwnerContract = value;
    }

    /**
     * Obtient la valeur de la propri�t� srvProviderInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSrvProviderInd() {
        return srvProviderInd;
    }

    /**
     * D�finit la valeur de la propri�t� srvProviderInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSrvProviderInd(Boolean value) {
        this.srvProviderInd = value;
    }

    /**
     * Obtient la valeur de la propri�t� fuServiceRelated.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFuServiceRelated() {
        return fuServiceRelated;
    }

    /**
     * D�finit la valeur de la propri�t� fuServiceRelated.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFuServiceRelated(String value) {
        this.fuServiceRelated = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpcode() {
        return rpcode;
    }

    /**
     * D�finit la valeur de la propri�t� rpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpcode(Long value) {
        this.rpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� rpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpcodePub() {
        return rpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� rpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpcodePub(String value) {
        this.rpcodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� csId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsId() {
        return csId;
    }

    /**
     * D�finit la valeur de la propri�t� csId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsId(Long value) {
        this.csId = value;
    }

    /**
     * Obtient la valeur de la propri�t� csIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsIdPub() {
        return csIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� csIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsIdPub(String value) {
        this.csIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� submId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSubmId() {
        return submId;
    }

    /**
     * D�finit la valeur de la propri�t� submId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSubmId(Long value) {
        this.submId = value;
    }

    /**
     * Obtient la valeur de la propri�t� submIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubmIdPub() {
        return submIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� submIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubmIdPub(String value) {
        this.submIdPub = value;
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

    /**
     * Obtient la valeur de la propri�t� paymentMethodInd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentMethodInd() {
        return paymentMethodInd;
    }

    /**
     * D�finit la valeur de la propri�t� paymentMethodInd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentMethodInd(String value) {
        this.paymentMethodInd = value;
    }

}
