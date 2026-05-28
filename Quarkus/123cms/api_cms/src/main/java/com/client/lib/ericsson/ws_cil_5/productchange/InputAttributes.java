
package com.client.lib.ericsson.ws_cil_5.productchange;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour inputAttributes complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;all&gt;
 *         &lt;element name="newRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="rpcodeNewPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="newServiceClassId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="newServiceClassIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="extProductId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="extProductIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="oldSpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="spcodeOldPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="newSpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="spcodeNewPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="sequenceOfServicesAndServicePackages" type="{http://ericsson.com/services/ws_CIL_5/productchange}sequenceOfServicesAndServicePackagesRequest" minOccurs="0"/&gt;
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/all&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {

    protected Long newRpcode;
    protected String rpcodeNewPub;
    protected Long newServiceClassId;
    protected String newServiceClassIdPub;
    protected Long extProductId;
    protected String extProductIdPub;
    protected Long oldSpcode;
    protected String spcodeOldPub;
    protected Long newSpcode;
    protected String spcodeNewPub;
    protected SequenceOfServicesAndServicePackagesRequest sequenceOfServicesAndServicePackages;
    protected Long coId;
    protected String coIdPub;
    protected String dirnum;

    /**
     * Obtient la valeur de la propriété newRpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNewRpcode() {
        return newRpcode;
    }

    /**
     * Définit la valeur de la propriété newRpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNewRpcode(Long value) {
        this.newRpcode = value;
    }

    /**
     * Obtient la valeur de la propriété rpcodeNewPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRpcodeNewPub() {
        return rpcodeNewPub;
    }

    /**
     * Définit la valeur de la propriété rpcodeNewPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRpcodeNewPub(String value) {
        this.rpcodeNewPub = value;
    }

    /**
     * Obtient la valeur de la propriété newServiceClassId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNewServiceClassId() {
        return newServiceClassId;
    }

    /**
     * Définit la valeur de la propriété newServiceClassId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNewServiceClassId(Long value) {
        this.newServiceClassId = value;
    }

    /**
     * Obtient la valeur de la propriété newServiceClassIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewServiceClassIdPub() {
        return newServiceClassIdPub;
    }

    /**
     * Définit la valeur de la propriété newServiceClassIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewServiceClassIdPub(String value) {
        this.newServiceClassIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété extProductId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getExtProductId() {
        return extProductId;
    }

    /**
     * Définit la valeur de la propriété extProductId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setExtProductId(Long value) {
        this.extProductId = value;
    }

    /**
     * Obtient la valeur de la propriété extProductIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtProductIdPub() {
        return extProductIdPub;
    }

    /**
     * Définit la valeur de la propriété extProductIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtProductIdPub(String value) {
        this.extProductIdPub = value;
    }

    /**
     * Obtient la valeur de la propriété oldSpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getOldSpcode() {
        return oldSpcode;
    }

    /**
     * Définit la valeur de la propriété oldSpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setOldSpcode(Long value) {
        this.oldSpcode = value;
    }

    /**
     * Obtient la valeur de la propriété spcodeOldPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpcodeOldPub() {
        return spcodeOldPub;
    }

    /**
     * Définit la valeur de la propriété spcodeOldPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodeOldPub(String value) {
        this.spcodeOldPub = value;
    }

    /**
     * Obtient la valeur de la propriété newSpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNewSpcode() {
        return newSpcode;
    }

    /**
     * Définit la valeur de la propriété newSpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNewSpcode(Long value) {
        this.newSpcode = value;
    }

    /**
     * Obtient la valeur de la propriété spcodeNewPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpcodeNewPub() {
        return spcodeNewPub;
    }

    /**
     * Définit la valeur de la propriété spcodeNewPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodeNewPub(String value) {
        this.spcodeNewPub = value;
    }

    /**
     * Obtient la valeur de la propriété sequenceOfServicesAndServicePackages.
     * 
     * @return
     *     possible object is
     *     {@link SequenceOfServicesAndServicePackagesRequest }
     *     
     */
    public SequenceOfServicesAndServicePackagesRequest getSequenceOfServicesAndServicePackages() {
        return sequenceOfServicesAndServicePackages;
    }

    /**
     * Définit la valeur de la propriété sequenceOfServicesAndServicePackages.
     * 
     * @param value
     *     allowed object is
     *     {@link SequenceOfServicesAndServicePackagesRequest }
     *     
     */
    public void setSequenceOfServicesAndServicePackages(SequenceOfServicesAndServicePackagesRequest value) {
        this.sequenceOfServicesAndServicePackages = value;
    }

    /**
     * Obtient la valeur de la propriété coId.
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
     * Définit la valeur de la propriété coId.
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
     * Obtient la valeur de la propriété coIdPub.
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
     * Définit la valeur de la propriété coIdPub.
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
     * Obtient la valeur de la propriété dirnum.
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
     * Définit la valeur de la propriété dirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirnum(String value) {
        this.dirnum = value;
    }

}
