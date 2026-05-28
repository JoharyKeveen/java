
package com.client.lib.ericsson.ws_cmi_5.storagemediumsearch;

import com.client.lib.lhsws.money.Money;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour allStoragemediumsListpartResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="allStoragemediumsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="stmedno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="smcId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dlCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="initialCredit" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="portNpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="smStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="smId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="linkedDnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="linkedPortNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "allStoragemediumsListpartResponse", propOrder = {

})
@XmlRootElement(name = "allStoragemediumsListpartResponse")
public class AllStoragemediumsListpartResponse {

    protected String stmedno;
    protected Long smcId;
    protected Long dlCode;
    protected Long hlcode;
    protected Money initialCredit;
    protected Long portNpcode;
    protected String smStatus;
    protected Long smId;
    protected Long linkedDnId;
    protected String linkedPortNum;

    /**
     * Obtient la valeur de la propriété stmedno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStmedno() {
        return stmedno;
    }

    /**
     * Définit la valeur de la propriété stmedno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStmedno(String value) {
        this.stmedno = value;
    }

    /**
     * Obtient la valeur de la propriété smcId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSmcId() {
        return smcId;
    }

    /**
     * Définit la valeur de la propriété smcId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSmcId(Long value) {
        this.smcId = value;
    }

    /**
     * Obtient la valeur de la propriété dlCode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDlCode() {
        return dlCode;
    }

    /**
     * Définit la valeur de la propriété dlCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDlCode(Long value) {
        this.dlCode = value;
    }

    /**
     * Obtient la valeur de la propriété hlcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHlcode() {
        return hlcode;
    }

    /**
     * Définit la valeur de la propriété hlcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHlcode(Long value) {
        this.hlcode = value;
    }

    /**
     * Obtient la valeur de la propriété initialCredit.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getInitialCredit() {
        return initialCredit;
    }

    /**
     * Définit la valeur de la propriété initialCredit.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setInitialCredit(Money value) {
        this.initialCredit = value;
    }

    /**
     * Obtient la valeur de la propriété portNpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPortNpcode() {
        return portNpcode;
    }

    /**
     * Définit la valeur de la propriété portNpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPortNpcode(Long value) {
        this.portNpcode = value;
    }

    /**
     * Obtient la valeur de la propriété smStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSmStatus() {
        return smStatus;
    }

    /**
     * Définit la valeur de la propriété smStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSmStatus(String value) {
        this.smStatus = value;
    }

    /**
     * Obtient la valeur de la propriété smId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSmId() {
        return smId;
    }

    /**
     * Définit la valeur de la propriété smId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSmId(Long value) {
        this.smId = value;
    }

    /**
     * Obtient la valeur de la propriété linkedDnId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getLinkedDnId() {
        return linkedDnId;
    }

    /**
     * Définit la valeur de la propriété linkedDnId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setLinkedDnId(Long value) {
        this.linkedDnId = value;
    }

    /**
     * Obtient la valeur de la propriété linkedPortNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinkedPortNum() {
        return linkedPortNum;
    }

    /**
     * Définit la valeur de la propriété linkedPortNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinkedPortNum(String value) {
        this.linkedPortNum = value;
    }

}
