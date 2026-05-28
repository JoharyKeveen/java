
package com.client.lib.ericsson.ws_cil_5.contractresourcesreplace;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour portsListpartRequest complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="portsListpartRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="oldPortNum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="portId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="hlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hlcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="retention" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "portsListpartRequest", propOrder = {

})
public class PortsListpartRequest {

    @XmlElement(required = true)
    protected String oldPortNum;
    protected Long portId;
    protected Long npcode;
    protected String npcodePub;
    protected Long hlcode;
    protected String hlcodePub;
    protected BigInteger retention;

    /**
     * Obtient la valeur de la propriété oldPortNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOldPortNum() {
        return oldPortNum;
    }

    /**
     * Définit la valeur de la propriété oldPortNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOldPortNum(String value) {
        this.oldPortNum = value;
    }

    /**
     * Obtient la valeur de la propriété portId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPortId() {
        return portId;
    }

    /**
     * Définit la valeur de la propriété portId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPortId(Long value) {
        this.portId = value;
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
     * Obtient la valeur de la propriété hlcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHlcodePub() {
        return hlcodePub;
    }

    /**
     * Définit la valeur de la propriété hlcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHlcodePub(String value) {
        this.hlcodePub = value;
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

}
