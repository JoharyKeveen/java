
package com.client.lib.ericsson.ws_cmi_5.ticklerssearch;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import java.math.BigInteger;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ericsson.services.ws_cmi_5.ticklerssearch package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _TicklersSearchResponse_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "ticklersSearchResponse");
    private final static QName _TicklersSearchRequest_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "ticklersSearchRequest");
    private final static QName _InputAttributesCsId_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "csId");
    private final static QName _InputAttributesCreationUser_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "creationUser");
    private final static QName _InputAttributesFromFollowUpDate_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "fromFollowUpDate");
    private final static QName _InputAttributesSrchCount_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "srchCount");
    private final static QName _InputAttributesOrdrCreationDate_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "ordrCreationDate");
    private final static QName _InputAttributesToCreationDate_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "toCreationDate");
    private final static QName _InputAttributesCoIdPub_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "coIdPub");
    private final static QName _InputAttributesTrId_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "trId");
    private final static QName _InputAttributesPartyRoleId_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "partyRoleId");
    private final static QName _InputAttributesFollowUpCode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "followUpCode");
    private final static QName _InputAttributesFollowUpUser_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "followUpUser");
    private final static QName _InputAttributesTickShdesList_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickShdesList");
    private final static QName _InputAttributesNotTickCode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "notTickCode");
    private final static QName _InputAttributesTickStatus_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickStatus");
    private final static QName _InputAttributesDirnum_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "dirnum");
    private final static QName _InputAttributesTickShdes_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickShdes");
    private final static QName _InputAttributesCoId_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "coId");
    private final static QName _InputAttributesTrMode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "trMode");
    private final static QName _InputAttributesCsIdPub_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "csIdPub");
    private final static QName _InputAttributesStartIndex_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "startIndex");
    private final static QName _InputAttributesPartyType_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "partyType");
    private final static QName _InputAttributesAdrName_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "adrName");
    private final static QName _InputAttributesTickYcoord_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickYcoord");
    private final static QName _InputAttributesModificationUser_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "modificationUser");
    private final static QName _InputAttributesIncludeSublevels_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "includeSublevels");
    private final static QName _InputAttributesPartyRoleShname_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "partyRoleShname");
    private final static QName _InputAttributesTickCode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickCode");
    private final static QName _InputAttributesIgnoreBuInd_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "ignoreBuInd");
    private final static QName _InputAttributesAdrFname_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "adrFname");
    private final static QName _InputAttributesSearcher_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "searcher");
    private final static QName _InputAttributesTickXcoord_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickXcoord");
    private final static QName _InputAttributesTickLdes_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickLdes");
    private final static QName _InputAttributesCsLevelCode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "csLevelCode");
    private final static QName _InputAttributesTickPriority_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "tickPriority");
    private final static QName _InputAttributesDistributionUser_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "distributionUser");
    private final static QName _InputAttributesCsCode_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "csCode");
    private final static QName _InputAttributesToFollowUpDate_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "toFollowUpDate");
    private final static QName _InputAttributesFromCreationDate_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "fromCreationDate");
    private final static QName _InputAttributesModificationDate_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "modificationDate");
    private final static QName _InputAttributesAdrLname_QNAME = new QName("http://ericsson.com/services/ws_CMI_5/ticklerssearch", "adrLname");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ericsson.services.ws_cmi_5.ticklerssearch
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link TicklersSearchResponse }
     * 
     */
    public TicklersSearchResponse createTicklersSearchResponse() {
        return new TicklersSearchResponse();
    }

    /**
     * Create an instance of {@link TicklersSearchRequest }
     * 
     */
    public TicklersSearchRequest createTicklersSearchRequest() {
        return new TicklersSearchRequest();
    }

    /**
     * Create an instance of {@link TickShdesListRequest }
     * 
     */
    public TickShdesListRequest createTickShdesListRequest() {
        return new TickShdesListRequest();
    }

    /**
     * Create an instance of {@link ResultResponse }
     * 
     */
    public ResultResponse createResultResponse() {
        return new ResultResponse();
    }

    /**
     * Create an instance of {@link ResultListpartResponse }
     * 
     */
    public ResultListpartResponse createResultListpartResponse() {
        return new ResultListpartResponse();
    }

    /**
     * Create an instance of {@link InputAttributes }
     * 
     */
    public InputAttributes createInputAttributes() {
        return new InputAttributes();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TicklersSearchResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "ticklersSearchResponse")
    public JAXBElement<TicklersSearchResponse> createTicklersSearchResponse(TicklersSearchResponse value) {
        return new JAXBElement<TicklersSearchResponse>(_TicklersSearchResponse_QNAME, TicklersSearchResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TicklersSearchRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "ticklersSearchRequest")
    public JAXBElement<TicklersSearchRequest> createTicklersSearchRequest(TicklersSearchRequest value) {
        return new JAXBElement<TicklersSearchRequest>(_TicklersSearchRequest_QNAME, TicklersSearchRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "csId", scope = InputAttributes.class)
    public JAXBElement<Long> createInputAttributesCsId(Long value) {
        return new JAXBElement<Long>(_InputAttributesCsId_QNAME, Long.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "creationUser", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesCreationUser(String value) {
        return new JAXBElement<String>(_InputAttributesCreationUser_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "fromFollowUpDate", scope = InputAttributes.class)
    public JAXBElement<XMLGregorianCalendar> createInputAttributesFromFollowUpDate(XMLGregorianCalendar value) {
        return new JAXBElement<XMLGregorianCalendar>(_InputAttributesFromFollowUpDate_QNAME, XMLGregorianCalendar.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "srchCount", scope = InputAttributes.class)
    public JAXBElement<Long> createInputAttributesSrchCount(Long value) {
        return new JAXBElement<Long>(_InputAttributesSrchCount_QNAME, Long.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "ordrCreationDate", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesOrdrCreationDate(String value) {
        return new JAXBElement<String>(_InputAttributesOrdrCreationDate_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "toCreationDate", scope = InputAttributes.class)
    public JAXBElement<XMLGregorianCalendar> createInputAttributesToCreationDate(XMLGregorianCalendar value) {
        return new JAXBElement<XMLGregorianCalendar>(_InputAttributesToCreationDate_QNAME, XMLGregorianCalendar.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "coIdPub", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesCoIdPub(String value) {
        return new JAXBElement<String>(_InputAttributesCoIdPub_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "trId", scope = InputAttributes.class)
    public JAXBElement<Long> createInputAttributesTrId(Long value) {
        return new JAXBElement<Long>(_InputAttributesTrId_QNAME, Long.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "partyRoleId", scope = InputAttributes.class)
    public JAXBElement<Long> createInputAttributesPartyRoleId(Long value) {
        return new JAXBElement<Long>(_InputAttributesPartyRoleId_QNAME, Long.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "followUpCode", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesFollowUpCode(String value) {
        return new JAXBElement<String>(_InputAttributesFollowUpCode_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "followUpUser", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesFollowUpUser(String value) {
        return new JAXBElement<String>(_InputAttributesFollowUpUser_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TickShdesListRequest }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickShdesList", scope = InputAttributes.class)
    public JAXBElement<TickShdesListRequest> createInputAttributesTickShdesList(TickShdesListRequest value) {
        return new JAXBElement<TickShdesListRequest>(_InputAttributesTickShdesList_QNAME, TickShdesListRequest.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "notTickCode", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesNotTickCode(String value) {
        return new JAXBElement<String>(_InputAttributesNotTickCode_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickStatus", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesTickStatus(String value) {
        return new JAXBElement<String>(_InputAttributesTickStatus_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "dirnum", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesDirnum(String value) {
        return new JAXBElement<String>(_InputAttributesDirnum_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickShdes", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesTickShdes(String value) {
        return new JAXBElement<String>(_InputAttributesTickShdes_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "coId", scope = InputAttributes.class)
    public JAXBElement<Long> createInputAttributesCoId(Long value) {
        return new JAXBElement<Long>(_InputAttributesCoId_QNAME, Long.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "trMode", scope = InputAttributes.class)
    public JAXBElement<Long> createInputAttributesTrMode(Long value) {
        return new JAXBElement<Long>(_InputAttributesTrMode_QNAME, Long.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "csIdPub", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesCsIdPub(String value) {
        return new JAXBElement<String>(_InputAttributesCsIdPub_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Long }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "startIndex", scope = InputAttributes.class)
    public JAXBElement<Long> createInputAttributesStartIndex(Long value) {
        return new JAXBElement<Long>(_InputAttributesStartIndex_QNAME, Long.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "partyType", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesPartyType(String value) {
        return new JAXBElement<String>(_InputAttributesPartyType_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "adrName", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesAdrName(String value) {
        return new JAXBElement<String>(_InputAttributesAdrName_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickYcoord", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesTickYcoord(String value) {
        return new JAXBElement<String>(_InputAttributesTickYcoord_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "modificationUser", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesModificationUser(String value) {
        return new JAXBElement<String>(_InputAttributesModificationUser_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "includeSublevels", scope = InputAttributes.class)
    public JAXBElement<Boolean> createInputAttributesIncludeSublevels(Boolean value) {
        return new JAXBElement<Boolean>(_InputAttributesIncludeSublevels_QNAME, Boolean.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "partyRoleShname", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesPartyRoleShname(String value) {
        return new JAXBElement<String>(_InputAttributesPartyRoleShname_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickCode", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesTickCode(String value) {
        return new JAXBElement<String>(_InputAttributesTickCode_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "ignoreBuInd", scope = InputAttributes.class)
    public JAXBElement<Boolean> createInputAttributesIgnoreBuInd(Boolean value) {
        return new JAXBElement<Boolean>(_InputAttributesIgnoreBuInd_QNAME, Boolean.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "adrFname", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesAdrFname(String value) {
        return new JAXBElement<String>(_InputAttributesAdrFname_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "searcher", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesSearcher(String value) {
        return new JAXBElement<String>(_InputAttributesSearcher_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickXcoord", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesTickXcoord(String value) {
        return new JAXBElement<String>(_InputAttributesTickXcoord_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickLdes", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesTickLdes(String value) {
        return new JAXBElement<String>(_InputAttributesTickLdes_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "csLevelCode", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesCsLevelCode(String value) {
        return new JAXBElement<String>(_InputAttributesCsLevelCode_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigInteger }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "tickPriority", scope = InputAttributes.class)
    public JAXBElement<BigInteger> createInputAttributesTickPriority(BigInteger value) {
        return new JAXBElement<BigInteger>(_InputAttributesTickPriority_QNAME, BigInteger.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "distributionUser", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesDistributionUser(String value) {
        return new JAXBElement<String>(_InputAttributesDistributionUser_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "csCode", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesCsCode(String value) {
        return new JAXBElement<String>(_InputAttributesCsCode_QNAME, String.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "toFollowUpDate", scope = InputAttributes.class)
    public JAXBElement<XMLGregorianCalendar> createInputAttributesToFollowUpDate(XMLGregorianCalendar value) {
        return new JAXBElement<XMLGregorianCalendar>(_InputAttributesToFollowUpDate_QNAME, XMLGregorianCalendar.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "fromCreationDate", scope = InputAttributes.class)
    public JAXBElement<XMLGregorianCalendar> createInputAttributesFromCreationDate(XMLGregorianCalendar value) {
        return new JAXBElement<XMLGregorianCalendar>(_InputAttributesFromCreationDate_QNAME, XMLGregorianCalendar.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "modificationDate", scope = InputAttributes.class)
    public JAXBElement<XMLGregorianCalendar> createInputAttributesModificationDate(XMLGregorianCalendar value) {
        return new JAXBElement<XMLGregorianCalendar>(_InputAttributesModificationDate_QNAME, XMLGregorianCalendar.class, InputAttributes.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ericsson.com/services/ws_CMI_5/ticklerssearch", name = "adrLname", scope = InputAttributes.class)
    public JAXBElement<String> createInputAttributesAdrLname(String value) {
        return new JAXBElement<String>(_InputAttributesAdrLname_QNAME, String.class, InputAttributes.class, value);
    }

}
