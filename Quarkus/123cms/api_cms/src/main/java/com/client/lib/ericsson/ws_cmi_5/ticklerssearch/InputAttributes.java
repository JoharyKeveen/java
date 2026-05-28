
package com.client.lib.ericsson.ws_cmi_5.ticklerssearch;

//import java.math.BigInteger;
//import java.utils.ArrayList;
//import java.utils.List;
//import javax.xml.bind.JAXBElement;
//import javax.xml.bind.annotation.XmlAccessType;
//import javax.xml.bind.annotation.XmlAccessorType;
//import javax.xml.bind.annotation.XmlElementRef;
//import javax.xml.bind.annotation.XmlElementRefs;
//import javax.xml.bind.annotation.XmlType;
//import javax.xml.datatype.XMLGregorianCalendar;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;

public class InputAttributes {

    protected XMLGregorianCalendar modificationDate;
    protected String tickLdes;
    protected String csIdPub;
    protected String modificationUser;
    protected String partyType;
    protected String distributionUser;
    protected Long trMode;
    protected Long partyRoleId;
    protected Boolean ignoreBuInd;
    protected XMLGregorianCalendar fromFollowUpDate;
    protected TickShdesListRequest tickShdesList;
    protected XMLGregorianCalendar toFollowUpDate;
    protected Long trId;
    protected String partyRoleShname;
    protected String csCode;
    protected String creationUser;
    protected Long srchCount;
    protected Long csLevelCode;
    protected String tickShdes;
    protected String coId;
    protected Long startIndex;
    protected XMLGregorianCalendar toCreationDate;
    protected XMLGregorianCalendar fromCreationDate;
    protected String followUpUser;
    protected BigInteger tickPriority;
    protected String adrName;
    protected String tickYcoord;
    protected String tickStatus;
    protected String followUpCode;
    protected String searcher;
    protected String adrLname;
    protected Long csId;
    protected String tickXcoord;
    protected String ordrCreationDate;
    protected String dirnum;
    protected String tickCode;
    protected Boolean includeSublevels;
    protected String coIdPub;
    protected String notTickCode;
    protected String adrFname;

    public XMLGregorianCalendar getModificationDate() {
        return modificationDate;
    }

    public void setModificationDate(XMLGregorianCalendar modificationDate) {
        this.modificationDate = modificationDate;
    }

    public String getTickLdes() {
        return tickLdes;
    }

    public void setTickLdes(String tickLdes) {
        this.tickLdes = tickLdes;
    }

    public String getCsIdPub() {
        return csIdPub;
    }

    public void setCsIdPub(String csIdPub) {
        this.csIdPub = csIdPub;
    }

    public String getModificationUser() {
        return modificationUser;
    }

    public void setModificationUser(String modificationUser) {
        this.modificationUser = modificationUser;
    }

    public String getPartyType() {
        return partyType;
    }

    public void setPartyType(String partyType) {
        this.partyType = partyType;
    }

    public String getDistributionUser() {
        return distributionUser;
    }

    public void setDistributionUser(String distributionUser) {
        this.distributionUser = distributionUser;
    }

    public Long getTrMode() {
        return trMode;
    }

    public void setTrMode(Long trMode) {
        this.trMode = trMode;
    }

    public Long getPartyRoleId() {
        return partyRoleId;
    }

    public void setPartyRoleId(Long partyRoleId) {
        this.partyRoleId = partyRoleId;
    }

    public Boolean getIgnoreBuInd() {
        return ignoreBuInd;
    }

    public void setIgnoreBuInd(Boolean ignoreBuInd) {
        this.ignoreBuInd = ignoreBuInd;
    }

    public XMLGregorianCalendar getFromFollowUpDate() {
        return fromFollowUpDate;
    }

    public void setFromFollowUpDate(XMLGregorianCalendar fromFollowUpDate) {
        this.fromFollowUpDate = fromFollowUpDate;
    }

    public TickShdesListRequest getTickShdesList() {
        return tickShdesList;
    }

    public void setTickShdesList(TickShdesListRequest tickShdesList) {
        this.tickShdesList = tickShdesList;
    }

    public XMLGregorianCalendar getToFollowUpDate() {
        return toFollowUpDate;
    }

    public void setToFollowUpDate(XMLGregorianCalendar toFollowUpDate) {
        this.toFollowUpDate = toFollowUpDate;
    }

    public Long getTrId() {
        return trId;
    }

    public void setTrId(Long trId) {
        this.trId = trId;
    }

    public String getPartyRoleShname() {
        return partyRoleShname;
    }

    public void setPartyRoleShname(String partyRoleShname) {
        this.partyRoleShname = partyRoleShname;
    }

    public String getCsCode() {
        return csCode;
    }

    public void setCsCode(String csCode) {
        this.csCode = csCode;
    }

    public String getCreationUser() {
        return creationUser;
    }

    public void setCreationUser(String creationUser) {
        this.creationUser = creationUser;
    }

    public Long getSrchCount() {
        return srchCount;
    }

    public void setSrchCount(Long srchCount) {
        this.srchCount = srchCount;
    }

    public Long getCsLevelCode() {
        return csLevelCode;
    }

    public void setCsLevelCode(Long csLevelCode) {
        this.csLevelCode = csLevelCode;
    }

    public String getTickShdes() {
        return tickShdes;
    }

    public void setTickShdes(String tickShdes) {
        this.tickShdes = tickShdes;
    }

    public String getCoId() {
        return coId;
    }

    public void setCoId(String coId) {
        this.coId = coId;
    }

    public Long getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(Long startIndex) {
        this.startIndex = startIndex;
    }

    public XMLGregorianCalendar getToCreationDate() {
        return toCreationDate;
    }

    public void setToCreationDate(XMLGregorianCalendar toCreationDate) {
        this.toCreationDate = toCreationDate;
    }

    public XMLGregorianCalendar getFromCreationDate() {
        return fromCreationDate;
    }

    public void setFromCreationDate(XMLGregorianCalendar fromCreationDate) {
        this.fromCreationDate = fromCreationDate;
    }

    public String getFollowUpUser() {
        return followUpUser;
    }

    public void setFollowUpUser(String followUpUser) {
        this.followUpUser = followUpUser;
    }

    public BigInteger getTickPriority() {
        return tickPriority;
    }

    public void setTickPriority(BigInteger tickPriority) {
        this.tickPriority = tickPriority;
    }

    public String getAdrName() {
        return adrName;
    }

    public void setAdrName(String adrName) {
        this.adrName = adrName;
    }

    public String getTickYcoord() {
        return tickYcoord;
    }

    public void setTickYcoord(String tickYcoord) {
        this.tickYcoord = tickYcoord;
    }

    public String getTickStatus() {
        return tickStatus;
    }

    public void setTickStatus(String tickStatus) {
        this.tickStatus = tickStatus;
    }

    public String getFollowUpCode() {
        return followUpCode;
    }

    public void setFollowUpCode(String followUpCode) {
        this.followUpCode = followUpCode;
    }

    public String getSearcher() {
        return searcher;
    }

    public void setSearcher(String searcher) {
        this.searcher = searcher;
    }

    public String getAdrLname() {
        return adrLname;
    }

    public void setAdrLname(String adrLname) {
        this.adrLname = adrLname;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public String getTickXcoord() {
        return tickXcoord;
    }

    public void setTickXcoord(String tickXcoord) {
        this.tickXcoord = tickXcoord;
    }

    public String getOrdrCreationDate() {
        return ordrCreationDate;
    }

    public void setOrdrCreationDate(String ordrCreationDate) {
        this.ordrCreationDate = ordrCreationDate;
    }

    public String getDirnum() {
        return dirnum;
    }

    public void setDirnum(String dirnum) {
        this.dirnum = dirnum;
    }

    public String getTickCode() {
        return tickCode;
    }

    public void setTickCode(String tickCode) {
        this.tickCode = tickCode;
    }

    public Boolean getIncludeSublevels() {
        return includeSublevels;
    }

    public void setIncludeSublevels(Boolean includeSublevels) {
        this.includeSublevels = includeSublevels;
    }

    public String getCoIdPub() {
        return coIdPub;
    }

    public void setCoIdPub(String coIdPub) {
        this.coIdPub = coIdPub;
    }

    public String getNotTickCode() {
        return notTickCode;
    }

    public void setNotTickCode(String notTickCode) {
        this.notTickCode = notTickCode;
    }

    public String getAdrFname() {
        return adrFname;
    }

    public void setAdrFname(String adrFname) {
        this.adrFname = adrFname;
    }



}
