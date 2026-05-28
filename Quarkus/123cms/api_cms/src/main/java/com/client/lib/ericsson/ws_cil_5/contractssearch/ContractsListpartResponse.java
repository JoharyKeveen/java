//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.01 � 04:40:43 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.contractssearch;


import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;


/**
 * <p>Classe Java pour contractsListpartResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractsListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contractTypeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="foreignPlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="homeBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="foreignBidGroupId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="lecCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="lecCoIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="buId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="csCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dirnumBlocks" type="{http://ericsson.com/services/ws_CIL_5/contractssearch}dirnumBlocksResponse" minOccurs="0"/>
 *         &lt;element name="adrFname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrLname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrStreet" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrStreetno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrZip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="adrCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="submId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="vpnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="externalind" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coActivated" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         &lt;element name="portNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="smNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="devPortNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="mainCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="mainCoIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="currentDn" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="dnPending" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="markedForRerating" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="csDealerid" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="paymentResp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csContrResp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paymentMethodInd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coTemplateId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coTemplateIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="salesChannels" type="{http://ericsson.com/services/ws_CIL_5/contractssearch}salesChannelsResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractsListpartResponse", propOrder = {

})
@XmlRootElement(name = "contractsListpartResponse")
public class ContractsListpartResponse extends WsReponse {

    protected Long contractTypeId;
    protected Long foreignPlcode;
    protected Long homeBidGroupId;
    protected Long foreignBidGroupId;
    protected Long lecCoId;
    protected String lecCoIdPub;
    protected Long buId;
    protected BigInteger coStatus;
    protected String csCode;
    protected String dirnum;
    protected DirnumBlocksResponse dirnumBlocks;
    protected String adrFname;
    protected String adrLname;
    protected String adrName;
    protected String adrStreet;
    protected String adrStreetno;
    protected String adrZip;
    protected String adrCity;
    protected Long submId;
    protected Long plcode;
    protected String coType;
    protected Long vpnId;
    protected Boolean externalind;
    protected Long rpcode;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar coActivated;
    protected String portNum;
    protected String smNum;
    protected String devPortNum;
    protected Long coId;
    protected String coIdPub;
    protected Long mainCoId;
    protected String mainCoIdPub;
    protected Long csId;
    protected String csIdPub;
    protected String description;
    protected Boolean currentDn;
    protected Boolean dnPending;
    protected Boolean markedForRerating;
    protected Long csDealerid;
    protected String paymentResp;
    protected String csContrResp;
    protected String paymentMethodInd;
    protected Long coTemplateId;
    protected String coTemplateIdPub;
    protected SalesChannelsResponse salesChannels;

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
     * Obtient la valeur de la propri�t� foreignPlcode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getForeignPlcode() {
        return foreignPlcode;
    }

    /**
     * D�finit la valeur de la propri�t� foreignPlcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setForeignPlcode(Long value) {
        this.foreignPlcode = value;
    }

    /**
     * Obtient la valeur de la propri�t� homeBidGroupId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHomeBidGroupId() {
        return homeBidGroupId;
    }

    /**
     * D�finit la valeur de la propri�t� homeBidGroupId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHomeBidGroupId(Long value) {
        this.homeBidGroupId = value;
    }

    /**
     * Obtient la valeur de la propri�t� foreignBidGroupId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getForeignBidGroupId() {
        return foreignBidGroupId;
    }

    /**
     * D�finit la valeur de la propri�t� foreignBidGroupId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setForeignBidGroupId(Long value) {
        this.foreignBidGroupId = value;
    }

    /**
     * Obtient la valeur de la propri�t� lecCoId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getLecCoId() {
        return lecCoId;
    }

    /**
     * D�finit la valeur de la propri�t� lecCoId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setLecCoId(Long value) {
        this.lecCoId = value;
    }

    /**
     * Obtient la valeur de la propri�t� lecCoIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLecCoIdPub() {
        return lecCoIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� lecCoIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLecCoIdPub(String value) {
        this.lecCoIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� buId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBuId() {
        return buId;
    }

    /**
     * D�finit la valeur de la propri�t� buId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBuId(Long value) {
        this.buId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coStatus.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCoStatus() {
        return coStatus;
    }

    /**
     * D�finit la valeur de la propri�t� coStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCoStatus(BigInteger value) {
        this.coStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� csCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsCode() {
        return csCode;
    }

    /**
     * D�finit la valeur de la propri�t� csCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsCode(String value) {
        this.csCode = value;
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
     * Obtient la valeur de la propri�t� dirnumBlocks.
     * 
     * @return
     *     possible object is
     *     {@link DirnumBlocksResponse }
     *     
     */
    public DirnumBlocksResponse getDirnumBlocks() {
        return dirnumBlocks;
    }

    /**
     * D�finit la valeur de la propri�t� dirnumBlocks.
     * 
     * @param value
     *     allowed object is
     *     {@link DirnumBlocksResponse }
     *     
     */
    public void setDirnumBlocks(DirnumBlocksResponse value) {
        this.dirnumBlocks = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrFname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrFname() {
        return adrFname;
    }

    /**
     * D�finit la valeur de la propri�t� adrFname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrFname(String value) {
        this.adrFname = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrLname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrLname() {
        return adrLname;
    }

    /**
     * D�finit la valeur de la propri�t� adrLname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrLname(String value) {
        this.adrLname = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrName() {
        return adrName;
    }

    /**
     * D�finit la valeur de la propri�t� adrName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrName(String value) {
        this.adrName = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrStreet.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrStreet() {
        return adrStreet;
    }

    /**
     * D�finit la valeur de la propri�t� adrStreet.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrStreet(String value) {
        this.adrStreet = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrStreetno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrStreetno() {
        return adrStreetno;
    }

    /**
     * D�finit la valeur de la propri�t� adrStreetno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrStreetno(String value) {
        this.adrStreetno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrZip.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrZip() {
        return adrZip;
    }

    /**
     * D�finit la valeur de la propri�t� adrZip.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrZip(String value) {
        this.adrZip = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrCity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrCity() {
        return adrCity;
    }

    /**
     * D�finit la valeur de la propri�t� adrCity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCity(String value) {
        this.adrCity = value;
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
     * Obtient la valeur de la propri�t� coType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoType() {
        return coType;
    }

    /**
     * D�finit la valeur de la propri�t� coType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoType(String value) {
        this.coType = value;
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
     * Obtient la valeur de la propri�t� externalind.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isExternalind() {
        return externalind;
    }

    /**
     * D�finit la valeur de la propri�t� externalind.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setExternalind(Boolean value) {
        this.externalind = value;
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
     * Obtient la valeur de la propri�t� coActivated.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCoActivated() {
        return coActivated;
    }

    /**
     * D�finit la valeur de la propri�t� coActivated.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCoActivated(XMLGregorianCalendar value) {
        this.coActivated = value;
    }

    /**
     * Obtient la valeur de la propri�t� portNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPortNum() {
        return portNum;
    }

    /**
     * D�finit la valeur de la propri�t� portNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPortNum(String value) {
        this.portNum = value;
    }

    /**
     * Obtient la valeur de la propri�t� smNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSmNum() {
        return smNum;
    }

    /**
     * D�finit la valeur de la propri�t� smNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSmNum(String value) {
        this.smNum = value;
    }

    /**
     * Obtient la valeur de la propri�t� devPortNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDevPortNum() {
        return devPortNum;
    }

    /**
     * D�finit la valeur de la propri�t� devPortNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDevPortNum(String value) {
        this.devPortNum = value;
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
     * Obtient la valeur de la propri�t� mainCoId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getMainCoId() {
        return mainCoId;
    }

    /**
     * D�finit la valeur de la propri�t� mainCoId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setMainCoId(Long value) {
        this.mainCoId = value;
    }

    /**
     * Obtient la valeur de la propri�t� mainCoIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMainCoIdPub() {
        return mainCoIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� mainCoIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMainCoIdPub(String value) {
        this.mainCoIdPub = value;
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
     * Obtient la valeur de la propri�t� description.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * D�finit la valeur de la propri�t� description.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Obtient la valeur de la propri�t� currentDn.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCurrentDn() {
        return currentDn;
    }

    /**
     * D�finit la valeur de la propri�t� currentDn.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCurrentDn(Boolean value) {
        this.currentDn = value;
    }

    /**
     * Obtient la valeur de la propri�t� dnPending.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isDnPending() {
        return dnPending;
    }

    /**
     * D�finit la valeur de la propri�t� dnPending.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setDnPending(Boolean value) {
        this.dnPending = value;
    }

    /**
     * Obtient la valeur de la propri�t� markedForRerating.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isMarkedForRerating() {
        return markedForRerating;
    }

    /**
     * D�finit la valeur de la propri�t� markedForRerating.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setMarkedForRerating(Boolean value) {
        this.markedForRerating = value;
    }

    /**
     * Obtient la valeur de la propri�t� csDealerid.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCsDealerid() {
        return csDealerid;
    }

    /**
     * D�finit la valeur de la propri�t� csDealerid.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCsDealerid(Long value) {
        this.csDealerid = value;
    }

    /**
     * Obtient la valeur de la propri�t� paymentResp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentResp() {
        return paymentResp;
    }

    /**
     * D�finit la valeur de la propri�t� paymentResp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentResp(String value) {
        this.paymentResp = value;
    }

    /**
     * Obtient la valeur de la propri�t� csContrResp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsContrResp() {
        return csContrResp;
    }

    /**
     * D�finit la valeur de la propri�t� csContrResp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsContrResp(String value) {
        this.csContrResp = value;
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

    /**
     * Obtient la valeur de la propri�t� coTemplateId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoTemplateId() {
        return coTemplateId;
    }

    /**
     * D�finit la valeur de la propri�t� coTemplateId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoTemplateId(Long value) {
        this.coTemplateId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coTemplateIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoTemplateIdPub() {
        return coTemplateIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� coTemplateIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoTemplateIdPub(String value) {
        this.coTemplateIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� salesChannels.
     * 
     * @return
     *     possible object is
     *     {@link SalesChannelsResponse }
     *     
     */
    public SalesChannelsResponse getSalesChannels() {
        return salesChannels;
    }

    /**
     * D�finit la valeur de la propri�t� salesChannels.
     * 
     * @param value
     *     allowed object is
     *     {@link SalesChannelsResponse }
     *     
     */
    public void setSalesChannels(SalesChannelsResponse value) {
        this.salesChannels = value;
    }

    @Override
    public String toString() {
        return "ContractsListpartResponse{" +
                "contractTypeId=" + contractTypeId +
                ", foreignPlcode=" + foreignPlcode +
                ", homeBidGroupId=" + homeBidGroupId +
                ", foreignBidGroupId=" + foreignBidGroupId +
                ", lecCoId=" + lecCoId +
                ", lecCoIdPub='" + lecCoIdPub + '\'' +
                ", buId=" + buId +
                ", coStatus=" + coStatus +
                ", csCode='" + csCode + '\'' +
                ", dirnum='" + dirnum + '\'' +
                ", dirnumBlocks=" + dirnumBlocks +
                ", adrFname='" + adrFname + '\'' +
                ", adrLname='" + adrLname + '\'' +
                ", adrName='" + adrName + '\'' +
                ", adrStreet='" + adrStreet + '\'' +
                ", adrStreetno='" + adrStreetno + '\'' +
                ", adrZip='" + adrZip + '\'' +
                ", adrCity='" + adrCity + '\'' +
                ", submId=" + submId +
                ", plcode=" + plcode +
                ", coType='" + coType + '\'' +
                ", vpnId=" + vpnId +
                ", externalind=" + externalind +
                ", rpcode=" + rpcode +
                ", coActivated=" + coActivated +
                ", portNum='" + portNum + '\'' +
                ", smNum='" + smNum + '\'' +
                ", devPortNum='" + devPortNum + '\'' +
                ", coId=" + coId +
                ", coIdPub='" + coIdPub + '\'' +
                ", mainCoId=" + mainCoId +
                ", mainCoIdPub='" + mainCoIdPub + '\'' +
                ", csId=" + csId +
                ", csIdPub='" + csIdPub + '\'' +
                ", description='" + description + '\'' +
                ", currentDn=" + currentDn +
                ", dnPending=" + dnPending +
                ", markedForRerating=" + markedForRerating +
                ", csDealerid=" + csDealerid +
                ", paymentResp='" + paymentResp + '\'' +
                ", csContrResp='" + csContrResp + '\'' +
                ", paymentMethodInd='" + paymentMethodInd + '\'' +
                ", coTemplateId=" + coTemplateId +
                ", coTemplateIdPub='" + coTemplateIdPub + '\'' +
                ", salesChannels=" + salesChannels +
                '}';
    }
}
