
package api.cms.domain.ContractsSearchService;

import java.math.BigInteger;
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
 *         &amp;lt;element name="partyType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="contractTypeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="types" type="{http://ericsson.com/services/ws_CMI_5/contractssearch}typesRequest" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="excludeSubscriberContracts" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="foreignPlcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="foreignPlcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="lecCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="lecCoIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="ignoreBuInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="searcher" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coStatus" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csDealerid" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csDealeridPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="smNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="related" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="portNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="devPortNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coPofu" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="paymentMethodInd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sccodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="dirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="mainDirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="billNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="useInstallationAddress" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrFname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrLname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrStreet" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrStreetno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrZip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrBirthdt" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrSocialseno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrDrivelicence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrPassportno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrCompno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrTaxno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="adrState" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="countryId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="countryIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="submId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="submIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="plcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="lowerExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="upperExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="srchCount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="linkedPublicDirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="vpnId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="vpnIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="vpnSubscriber" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="externalind" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="laMemberContract" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="flagCase" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="flagMatchcode" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="startIndex" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="nonPendingOnly" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="callDetail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="markedForRerating" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="bscsContract" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="familyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csLevelCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="paymentResp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="csContrResp" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rootCsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="rootCsIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="fuPackId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="fuPackIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="fuCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="fuCoIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="fuSncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="fuSncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="snStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="notInServiceCriteria" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="prmId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="parameterValues" type="{http://ericsson.com/services/ws_CMI_5/contractssearch}parameterValuesRequest" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="salesChannel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="ownerCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="ownerCoIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sharedAccountPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="sharedAccountPackageIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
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

    protected String partyType;
    protected Long contractTypeId;
    protected TypesRequest types;
    protected Boolean excludeSubscriberContracts;
    protected Long foreignPlcode;
    protected String foreignPlcodePub;
    protected Long lecCoId;
    protected String lecCoIdPub;
    protected Boolean ignoreBuInd;
    protected String searcher;
    protected String coUser;
    protected BigInteger coStatus;
    protected String csCode;
    protected String csStatus;
    protected Long csDealerid;
    protected String csDealeridPub;
    protected String smNum;
    protected String related;
    protected String portNum;
    protected String devPortNum;
    protected Long sncode;
    protected String sncodePub;
    protected Boolean coPofu;
    protected Long rpcode;
    protected String rpcodePub;
    protected String paymentMethodInd;
    protected Long sccode;
    protected String sccodePub;
    protected String dirnum;
    protected String mainDirnum;
    protected String billNo;
    protected Boolean useInstallationAddress;
    protected String adrName;
    protected String adrFname;
    protected String adrLname;
    protected String adrStreet;
    protected String adrStreetno;
    protected String adrZip;
    protected String adrCity;
    protected String adrEmail;
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar adrBirthdt;
    protected String adrSocialseno;
    protected String adrDrivelicence;
    protected String adrPassportno;
    protected String adrCompno;
    protected String adrTaxno;
    protected String adrState;
    protected Long countryId;
    protected String countryIdPub;
    protected Long submId;
    protected String submIdPub;
    protected Long plcode;
    protected String plcodePub;
    protected String lowerExt;
    protected String upperExt;
    protected Long srchCount;
    protected String linkedPublicDirnum;
    protected Long vpnId;
    protected String vpnIdPub;
    protected Boolean vpnSubscriber;
    protected Boolean externalind;
    protected Boolean laMemberContract;
    protected Boolean flagCase;
    protected Boolean flagMatchcode;
    protected String description;
    protected Long coId;
    protected String coIdPub;
    protected Long csId;
    protected String csIdPub;
    protected Long startIndex;
    protected Boolean nonPendingOnly;
    protected String callDetail;
    protected Boolean markedForRerating;
    protected Boolean bscsContract;
    protected Long familyId;
    protected String csLevelCode;
    protected Boolean paymentResp;
    protected Boolean csContrResp;
    protected Long rootCsId;
    protected String rootCsIdPub;
    protected Long fuPackId;
    protected String fuPackIdPub;
    protected Long fuCoId;
    protected String fuCoIdPub;
    protected Long fuSncode;
    protected String fuSncodePub;
    protected String snStatus;
    protected Boolean notInServiceCriteria;
    protected Long prmId;
    protected ParameterValuesRequest parameterValues;
    protected String salesChannel;
    protected Long ownerCoId;
    protected String ownerCoIdPub;
    protected Long sharedAccountPackageId;
    protected String sharedAccountPackageIdPub;

    /**
     * Obtient la valeur de la propri�t� partyType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartyType() {
        return partyType;
    }

    /**
     * D�finit la valeur de la propri�t� partyType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartyType(String value) {
        this.partyType = value;
    }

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
     * Obtient la valeur de la propri�t� types.
     * 
     * @return
     *     possible object is
     *     {@link TypesRequest }
     *     
     */
    public TypesRequest getTypes() {
        return types;
    }

    /**
     * D�finit la valeur de la propri�t� types.
     * 
     * @param value
     *     allowed object is
     *     {@link TypesRequest }
     *     
     */
    public void setTypes(TypesRequest value) {
        this.types = value;
    }

    /**
     * Obtient la valeur de la propri�t� excludeSubscriberContracts.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isExcludeSubscriberContracts() {
        return excludeSubscriberContracts;
    }

    /**
     * D�finit la valeur de la propri�t� excludeSubscriberContracts.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setExcludeSubscriberContracts(Boolean value) {
        this.excludeSubscriberContracts = value;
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
     * Obtient la valeur de la propri�t� foreignPlcodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getForeignPlcodePub() {
        return foreignPlcodePub;
    }

    /**
     * D�finit la valeur de la propri�t� foreignPlcodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setForeignPlcodePub(String value) {
        this.foreignPlcodePub = value;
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
     * Obtient la valeur de la propri�t� ignoreBuInd.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isIgnoreBuInd() {
        return ignoreBuInd;
    }

    /**
     * D�finit la valeur de la propri�t� ignoreBuInd.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setIgnoreBuInd(Boolean value) {
        this.ignoreBuInd = value;
    }

    /**
     * Obtient la valeur de la propri�t� searcher.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSearcher() {
        return searcher;
    }

    /**
     * D�finit la valeur de la propri�t� searcher.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSearcher(String value) {
        this.searcher = value;
    }

    /**
     * Obtient la valeur de la propri�t� coUser.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoUser() {
        return coUser;
    }

    /**
     * D�finit la valeur de la propri�t� coUser.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoUser(String value) {
        this.coUser = value;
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
     * Obtient la valeur de la propri�t� csStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsStatus() {
        return csStatus;
    }

    /**
     * D�finit la valeur de la propri�t� csStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsStatus(String value) {
        this.csStatus = value;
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
     * Obtient la valeur de la propri�t� csDealeridPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsDealeridPub() {
        return csDealeridPub;
    }

    /**
     * D�finit la valeur de la propri�t� csDealeridPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsDealeridPub(String value) {
        this.csDealeridPub = value;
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
     * Obtient la valeur de la propri�t� related.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRelated() {
        return related;
    }

    /**
     * D�finit la valeur de la propri�t� related.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRelated(String value) {
        this.related = value;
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
     * Obtient la valeur de la propri�t� coPofu.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCoPofu() {
        return coPofu;
    }

    /**
     * D�finit la valeur de la propri�t� coPofu.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCoPofu(Boolean value) {
        this.coPofu = value;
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
     * Obtient la valeur de la propri�t� mainDirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMainDirnum() {
        return mainDirnum;
    }

    /**
     * D�finit la valeur de la propri�t� mainDirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMainDirnum(String value) {
        this.mainDirnum = value;
    }

    /**
     * Obtient la valeur de la propri�t� billNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillNo() {
        return billNo;
    }

    /**
     * D�finit la valeur de la propri�t� billNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillNo(String value) {
        this.billNo = value;
    }

    /**
     * Obtient la valeur de la propri�t� useInstallationAddress.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isUseInstallationAddress() {
        return useInstallationAddress;
    }

    /**
     * D�finit la valeur de la propri�t� useInstallationAddress.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setUseInstallationAddress(Boolean value) {
        this.useInstallationAddress = value;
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
     * Obtient la valeur de la propri�t� adrEmail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrEmail() {
        return adrEmail;
    }

    /**
     * D�finit la valeur de la propri�t� adrEmail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrEmail(String value) {
        this.adrEmail = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrBirthdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAdrBirthdt() {
        return adrBirthdt;
    }

    /**
     * D�finit la valeur de la propri�t� adrBirthdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAdrBirthdt(XMLGregorianCalendar value) {
        this.adrBirthdt = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrSocialseno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrSocialseno() {
        return adrSocialseno;
    }

    /**
     * D�finit la valeur de la propri�t� adrSocialseno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrSocialseno(String value) {
        this.adrSocialseno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrDrivelicence.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrDrivelicence() {
        return adrDrivelicence;
    }

    /**
     * D�finit la valeur de la propri�t� adrDrivelicence.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrDrivelicence(String value) {
        this.adrDrivelicence = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrPassportno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrPassportno() {
        return adrPassportno;
    }

    /**
     * D�finit la valeur de la propri�t� adrPassportno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrPassportno(String value) {
        this.adrPassportno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrCompno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrCompno() {
        return adrCompno;
    }

    /**
     * D�finit la valeur de la propri�t� adrCompno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrCompno(String value) {
        this.adrCompno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrTaxno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrTaxno() {
        return adrTaxno;
    }

    /**
     * D�finit la valeur de la propri�t� adrTaxno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrTaxno(String value) {
        this.adrTaxno = value;
    }

    /**
     * Obtient la valeur de la propri�t� adrState.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdrState() {
        return adrState;
    }

    /**
     * D�finit la valeur de la propri�t� adrState.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdrState(String value) {
        this.adrState = value;
    }

    /**
     * Obtient la valeur de la propri�t� countryId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCountryId() {
        return countryId;
    }

    /**
     * D�finit la valeur de la propri�t� countryId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCountryId(Long value) {
        this.countryId = value;
    }

    /**
     * Obtient la valeur de la propri�t� countryIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCountryIdPub() {
        return countryIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� countryIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCountryIdPub(String value) {
        this.countryIdPub = value;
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
     * Obtient la valeur de la propri�t� srchCount.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSrchCount() {
        return srchCount;
    }

    /**
     * D�finit la valeur de la propri�t� srchCount.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSrchCount(Long value) {
        this.srchCount = value;
    }

    /**
     * Obtient la valeur de la propri�t� linkedPublicDirnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinkedPublicDirnum() {
        return linkedPublicDirnum;
    }

    /**
     * D�finit la valeur de la propri�t� linkedPublicDirnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinkedPublicDirnum(String value) {
        this.linkedPublicDirnum = value;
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
     * Obtient la valeur de la propri�t� vpnSubscriber.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isVpnSubscriber() {
        return vpnSubscriber;
    }

    /**
     * D�finit la valeur de la propri�t� vpnSubscriber.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setVpnSubscriber(Boolean value) {
        this.vpnSubscriber = value;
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
     * Obtient la valeur de la propri�t� laMemberContract.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isLaMemberContract() {
        return laMemberContract;
    }

    /**
     * D�finit la valeur de la propri�t� laMemberContract.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setLaMemberContract(Boolean value) {
        this.laMemberContract = value;
    }

    /**
     * Obtient la valeur de la propri�t� flagCase.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFlagCase() {
        return flagCase;
    }

    /**
     * D�finit la valeur de la propri�t� flagCase.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFlagCase(Boolean value) {
        this.flagCase = value;
    }

    /**
     * Obtient la valeur de la propri�t� flagMatchcode.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isFlagMatchcode() {
        return flagMatchcode;
    }

    /**
     * D�finit la valeur de la propri�t� flagMatchcode.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setFlagMatchcode(Boolean value) {
        this.flagMatchcode = value;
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
     * Obtient la valeur de la propri�t� startIndex.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getStartIndex() {
        return startIndex;
    }

    /**
     * D�finit la valeur de la propri�t� startIndex.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setStartIndex(Long value) {
        this.startIndex = value;
    }

    /**
     * Obtient la valeur de la propri�t� nonPendingOnly.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isNonPendingOnly() {
        return nonPendingOnly;
    }

    /**
     * D�finit la valeur de la propri�t� nonPendingOnly.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setNonPendingOnly(Boolean value) {
        this.nonPendingOnly = value;
    }

    /**
     * Obtient la valeur de la propri�t� callDetail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCallDetail() {
        return callDetail;
    }

    /**
     * D�finit la valeur de la propri�t� callDetail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCallDetail(String value) {
        this.callDetail = value;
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
     * Obtient la valeur de la propri�t� bscsContract.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isBscsContract() {
        return bscsContract;
    }

    /**
     * D�finit la valeur de la propri�t� bscsContract.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setBscsContract(Boolean value) {
        this.bscsContract = value;
    }

    /**
     * Obtient la valeur de la propri�t� familyId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFamilyId() {
        return familyId;
    }

    /**
     * D�finit la valeur de la propri�t� familyId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFamilyId(Long value) {
        this.familyId = value;
    }

    /**
     * Obtient la valeur de la propri�t� csLevelCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCsLevelCode() {
        return csLevelCode;
    }

    /**
     * D�finit la valeur de la propri�t� csLevelCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCsLevelCode(String value) {
        this.csLevelCode = value;
    }

    /**
     * Obtient la valeur de la propri�t� paymentResp.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isPaymentResp() {
        return paymentResp;
    }

    /**
     * D�finit la valeur de la propri�t� paymentResp.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setPaymentResp(Boolean value) {
        this.paymentResp = value;
    }

    /**
     * Obtient la valeur de la propri�t� csContrResp.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCsContrResp() {
        return csContrResp;
    }

    /**
     * D�finit la valeur de la propri�t� csContrResp.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCsContrResp(Boolean value) {
        this.csContrResp = value;
    }

    /**
     * Obtient la valeur de la propri�t� rootCsId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRootCsId() {
        return rootCsId;
    }

    /**
     * D�finit la valeur de la propri�t� rootCsId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRootCsId(Long value) {
        this.rootCsId = value;
    }

    /**
     * Obtient la valeur de la propri�t� rootCsIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRootCsIdPub() {
        return rootCsIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� rootCsIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRootCsIdPub(String value) {
        this.rootCsIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� fuPackId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFuPackId() {
        return fuPackId;
    }

    /**
     * D�finit la valeur de la propri�t� fuPackId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFuPackId(Long value) {
        this.fuPackId = value;
    }

    /**
     * Obtient la valeur de la propri�t� fuPackIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFuPackIdPub() {
        return fuPackIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� fuPackIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFuPackIdPub(String value) {
        this.fuPackIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� fuCoId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFuCoId() {
        return fuCoId;
    }

    /**
     * D�finit la valeur de la propri�t� fuCoId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFuCoId(Long value) {
        this.fuCoId = value;
    }

    /**
     * Obtient la valeur de la propri�t� fuCoIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFuCoIdPub() {
        return fuCoIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� fuCoIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFuCoIdPub(String value) {
        this.fuCoIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� fuSncode.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFuSncode() {
        return fuSncode;
    }

    /**
     * D�finit la valeur de la propri�t� fuSncode.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFuSncode(Long value) {
        this.fuSncode = value;
    }

    /**
     * Obtient la valeur de la propri�t� fuSncodePub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFuSncodePub() {
        return fuSncodePub;
    }

    /**
     * D�finit la valeur de la propri�t� fuSncodePub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFuSncodePub(String value) {
        this.fuSncodePub = value;
    }

    /**
     * Obtient la valeur de la propri�t� snStatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSnStatus() {
        return snStatus;
    }

    /**
     * D�finit la valeur de la propri�t� snStatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSnStatus(String value) {
        this.snStatus = value;
    }

    /**
     * Obtient la valeur de la propri�t� notInServiceCriteria.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isNotInServiceCriteria() {
        return notInServiceCriteria;
    }

    /**
     * D�finit la valeur de la propri�t� notInServiceCriteria.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setNotInServiceCriteria(Boolean value) {
        this.notInServiceCriteria = value;
    }

    /**
     * Obtient la valeur de la propri�t� prmId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPrmId() {
        return prmId;
    }

    /**
     * D�finit la valeur de la propri�t� prmId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPrmId(Long value) {
        this.prmId = value;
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
     * Obtient la valeur de la propri�t� salesChannel.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSalesChannel() {
        return salesChannel;
    }

    /**
     * D�finit la valeur de la propri�t� salesChannel.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSalesChannel(String value) {
        this.salesChannel = value;
    }

    /**
     * Obtient la valeur de la propri�t� ownerCoId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getOwnerCoId() {
        return ownerCoId;
    }

    /**
     * D�finit la valeur de la propri�t� ownerCoId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setOwnerCoId(Long value) {
        this.ownerCoId = value;
    }

    /**
     * Obtient la valeur de la propri�t� ownerCoIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOwnerCoIdPub() {
        return ownerCoIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� ownerCoIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOwnerCoIdPub(String value) {
        this.ownerCoIdPub = value;
    }

    /**
     * Obtient la valeur de la propri�t� sharedAccountPackageId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSharedAccountPackageId() {
        return sharedAccountPackageId;
    }

    /**
     * D�finit la valeur de la propri�t� sharedAccountPackageId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSharedAccountPackageId(Long value) {
        this.sharedAccountPackageId = value;
    }

    /**
     * Obtient la valeur de la propri�t� sharedAccountPackageIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSharedAccountPackageIdPub() {
        return sharedAccountPackageIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� sharedAccountPackageIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSharedAccountPackageIdPub(String value) {
        this.sharedAccountPackageIdPub = value;
    }

}
