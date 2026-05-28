
package com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigInteger;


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
 *         &lt;element name="npcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="npcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="plcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="submId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="submIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="hlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hlcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="hmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hmcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="vpnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="vpnIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prefix" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="publicDnNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="publicNpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="publicNpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="requiredMappingRule" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="searchBlock" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="minBlkSize" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="maxBlkSize" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="parameterValues" type="{http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch}parameterValuesRequest" minOccurs="0"/>
 *         &lt;element name="dntypes" type="{http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch}dntypesRequest" minOccurs="0"/>
 *         &lt;element name="statuses" type="{http://ericsson.com/services/ws_CIL_5/genericdirectorynumbersearch}statusesRequest" minOccurs="0"/>
 *         &lt;element name="searchCount" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="reservation" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rscode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rscodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlRootElement(name = "inputAttributes")
public class InputAttributes {

    protected Long npcode;
    protected String npcodePub;
    protected Long plcode;
    protected String plcodePub;
    protected String dirnum;
    protected Long submId;
    protected String submIdPub;
    protected Long hlcode;
    protected String hlcodePub;
    protected Long hmcode;
    protected String hmcodePub;
    protected Long vpnId;
    protected String vpnIdPub;
    protected String prefix;
    protected String publicDnNum;
    protected Long publicNpcode;
    protected String publicNpcodePub;
    protected Long sncode;
    protected String sncodePub;
    protected Boolean requiredMappingRule;
    protected Boolean searchBlock;
    protected BigInteger minBlkSize;
    protected BigInteger maxBlkSize;
    protected ParameterValuesRequest parameterValues;
    protected DntypesRequest dntypes;
    protected StatusesRequest statuses;
    protected BigInteger searchCount;
    protected Boolean reservation;
    protected Long csId;
    protected String csIdPub;
    protected Long rscode;
    protected String rscodePub;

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
     * Obtient la valeur de la propri�t� hlcode.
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
     * D�finit la valeur de la propri�t� hlcode.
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
     * Obtient la valeur de la propri�t� hlcodePub.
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
     * D�finit la valeur de la propri�t� hlcodePub.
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
     * Obtient la valeur de la propri�t� prefix.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrefix() {
        return prefix;
    }

    /**
     * D�finit la valeur de la propri�t� prefix.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrefix(String value) {
        this.prefix = value;
    }

    /**
     * Obtient la valeur de la propri�t� publicDnNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPublicDnNum() {
        return publicDnNum;
    }

    /**
     * D�finit la valeur de la propri�t� publicDnNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPublicDnNum(String value) {
        this.publicDnNum = value;
    }

    /**
     * Obtient la valeur de la propri�t� publicNpcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPublicNpcode() {
        return publicNpcode;
    }

    /**
     * D�finit la valeur de la propri�t� publicNpcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPublicNpcode(Long value) {
        this.publicNpcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� publicNpcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPublicNpcodePub() {
        return publicNpcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� publicNpcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPublicNpcodePub(String value) {
        this.publicNpcodePub = value;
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
     * Obtient la valeur de la propri�t� requiredMappingRule.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRequiredMappingRule() {
        return requiredMappingRule;
    }

    /**
     * D�finit la valeur de la propri�t� requiredMappingRule.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRequiredMappingRule(Boolean value) {
        this.requiredMappingRule = value;
    }

    /**
     * Obtient la valeur de la propri�t� searchBlock.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSearchBlock() {
        return searchBlock;
    }

    /**
     * D�finit la valeur de la propri�t� searchBlock.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSearchBlock(Boolean value) {
        this.searchBlock = value;
    }

    /**
     * Obtient la valeur de la propri�t� minBlkSize.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getMinBlkSize() {
        return minBlkSize;
    }

    /**
     * D�finit la valeur de la propri�t� minBlkSize.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setMinBlkSize(BigInteger value) {
        this.minBlkSize = value;
    }

    /**
     * Obtient la valeur de la propri�t� maxBlkSize.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getMaxBlkSize() {
        return maxBlkSize;
    }

    /**
     * D�finit la valeur de la propri�t� maxBlkSize.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setMaxBlkSize(BigInteger value) {
        this.maxBlkSize = value;
    }

    /**
     * Obtient la valeur de la propri�t� parameterValues.
     * 
     * @return
     *     possible object is
     *     {@link ParameterValuesRequest }
     *     
     */
    public ParameterValuesRequest getParameterValues() {
        return parameterValues;
    }

    /**
     * D�finit la valeur de la propri�t� parameterValues.
     * 
     * @param value
     *     allowed object is
     *     {@link ParameterValuesRequest }
     *     
     */
    public void setParameterValues(ParameterValuesRequest value) {
        this.parameterValues = value;
    }

    /**
     * Obtient la valeur de la propri�t� dntypes.
     * 
     * @return
     *     possible object is
     *     {@link DntypesRequest }
     *     
     */
    public DntypesRequest getDntypes() {
        return dntypes;
    }

    /**
     * D�finit la valeur de la propri�t� dntypes.
     * 
     * @param value
     *     allowed object is
     *     {@link DntypesRequest }
     *     
     */
    public void setDntypes(DntypesRequest value) {
        this.dntypes = value;
    }

    /**
     * Obtient la valeur de la propri�t� statuses.
     * 
     * @return
     *     possible object is
     *     {@link StatusesRequest }
     *     
     */
    public StatusesRequest getStatuses() {
        return statuses;
    }

    /**
     * D�finit la valeur de la propri�t� statuses.
     * 
     * @param value
     *     allowed object is
     *     {@link StatusesRequest }
     *     
     */
    public void setStatuses(StatusesRequest value) {
        this.statuses = value;
    }

    /**
     * Obtient la valeur de la propri�t� searchCount.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSearchCount() {
        return searchCount;
    }

    /**
     * D�finit la valeur de la propri�t� searchCount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSearchCount(BigInteger value) {
        this.searchCount = value;
    }

    /**
     * Obtient la valeur de la propri�t� reservation.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isReservation() {
        return reservation;
    }

    /**
     * D�finit la valeur de la propri�t� reservation.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setReservation(Boolean value) {
        this.reservation = value;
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
     * Obtient la valeur de la propri�t� rscode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRscode() {
        return rscode;
    }

    /**
     * D�finit la valeur de la propri�t� rscode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRscode(Long value) {
        this.rscode = value;
    }

    /**
     * Obtient la valeur de la propri�t� rscodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRscodePub() {
        return rscodePub;
    }

    /**
     * D�finit la valeur de la propri�t� rscodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRscodePub(String value) {
        this.rscodePub = value;
    }



}
