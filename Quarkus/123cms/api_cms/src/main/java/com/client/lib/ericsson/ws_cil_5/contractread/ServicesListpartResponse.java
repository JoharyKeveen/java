
package com.client.lib.ericsson.ws_cil_5.contractread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigInteger;


/**
 * <p>Classe Java pour servicesListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="servicesListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="des" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coSnStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="coSnPendingStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="coReqPending" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "servicesListpartResponse", propOrder = {

})
@XmlRootElement(name = "servicesListpartResponse")
public class ServicesListpartResponse {

    protected Long sncode;
    protected String sncodePub;
    protected String des;
    protected Long profileId;
    protected BigInteger coSnStatus;
    protected BigInteger coSnPendingStatus;
    protected Long coReqPending;
    protected Long spcode;
    protected String spcodePub;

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
     * Obtient la valeur de la propri�t� profileId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getProfileId() {
        return profileId;
    }

    /**
     * D�finit la valeur de la propri�t� profileId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setProfileId(Long value) {
        this.profileId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coSnStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoSnStatus() {
        return coSnStatus;
    }

    /**
     * D�finit la valeur de la propri�t� coSnStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoSnStatus(BigInteger value) {
        this.coSnStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� coSnPendingStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoSnPendingStatus() {
        return coSnPendingStatus;
    }

    /**
     * D�finit la valeur de la propri�t� coSnPendingStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoSnPendingStatus(BigInteger value) {
        this.coSnPendingStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� coReqPending.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoReqPending() {
        return coReqPending;
    }

    /**
     * D�finit la valeur de la propri�t� coReqPending.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoReqPending(Long value) {
        this.coReqPending = value;
    }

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

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }
}
