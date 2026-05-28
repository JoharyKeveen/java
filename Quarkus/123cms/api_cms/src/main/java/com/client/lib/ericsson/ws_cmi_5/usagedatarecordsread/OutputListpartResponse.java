
package com.client.lib.ericsson.ws_cmi_5.usagedatarecordsread;

import com.client.lib.lhsws.money.Money;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;


/**
 * <p>Java class for outputListpartResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="outputListpartResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="cdrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="count" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cdrSubId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rerateSeqno" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="rerateRecordType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rerateReasonId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="udrBasepartId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="udrChargepartId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="billedInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="roamingInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="ctId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ctVsn" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ceId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="plId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cpIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="csIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="serviceCallId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="udrId" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="navPoint" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="udrFileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="callId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="origCdrId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="tapSeqNum" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rapSeqNum" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="eqNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="eqClass" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="switchAddr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="callingparty" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="calledparty" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="anonymcalledparty" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="scuId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="priorityCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="camelMscAddress" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="camelRefNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="custUserProfileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="thirdPartyInfo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="destination" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="invoiceno" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="clirStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="chargingCharacteristics" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="deviceNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="homePlCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="netElementNetworkCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="rpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rpVersion" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="spcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="sncodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cellAddr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="xfileNetRateIc" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="xfileNetRateIcAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="reverseCharging" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="type" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="followUpCallType" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="cdrGenerator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="duration" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="uomCode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="uomCodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="uplinkVolume" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="uplinkVolumeUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="downlinkVolume" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="downlinkVolumeUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="dataVolume" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="dataVolumeUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="messageVolume" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="messageVolumeUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="eventVolume" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="eventVolumeUmcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsReqPrecedence" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsReqReliability" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsReqDelay" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsReqPeakThroughput" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsReqMeanThroughput" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsNegPrecedence" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsNegReliability" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsNegDelay" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsNegPeakThroughput" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsNegMeanThroughput" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="gprsProfile" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqTraffic" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqMaxBitrateDown" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqMaxBitrateUp" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqSduErrRatio" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqErrorneousSdu" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqAllcRetnPrior" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqDeliveryOrder" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqTransferDelay" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqMaxSduSize" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqResidualBer" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsReqHandlingPriority" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegTraffic" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegMaxBitrateDown" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegMaxBitrateUp" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegSduErrRatio" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegErrorneousSdu" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegAllcRetnPrior" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegDeliveryOrder" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegTransferDelay" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegMaxSduSize" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegResidualBer" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umtsNegHandlingPriority" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hscsdFnur" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hscsdAiur" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hscsdChannelsMax" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hscsdChannelsUsed" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hscsdChannelsCodingUsed" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hscsdChannelsCodingAcc" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="hscsdInitParty" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="businessInfoCPFieldRef" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="businessInfoOPFieldRef" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="tzname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="xfileNetRate" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="xfileExternalCharge" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="vasCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="actionDesc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bsId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="vpnCallType" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="servedPdpAddress" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="prepayInd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="homeTerminatedInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="result" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bopPkgId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bopPkgIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bopPkgVers" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bopPurposeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bopPurposeIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cashFlowDirection" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bopAlternativeInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="altRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="altRpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="altSpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="altSpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="altUsedRpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="altUsedRpVersion" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="altUsedSpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="altUsedSpcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="bundlePurchase" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bundleUsage" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="bundleId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="bundlePurchaseId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="chargeType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="origStart" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="rfa" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="taxrate" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="rfaCurr" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ratedFlatAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="ratedTaxAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="ratedVolume" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="ratedVolumeUom" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pricingAlternativeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="pricingAlternativeIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rateType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ttname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="effFreeAm" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="currencyId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="currencyIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="effDiscountedAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="effExtTax" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/>
 *         &lt;element name="effExtTaxAmount" type="{http://lhsgroup.com/lhsws/money}money" minOccurs="0"/>
 *         &lt;element name="effExtAmTaxed" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="effExtTaxTaxed" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="umcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="umcodePub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="effRatV" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="effRatCl" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="effRoundV" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="freeUnitsList" type="{http://ericsson.com/services/ws_CMI_5/usagedatarecordsread}freeUnitsListResponse" minOccurs="0"/>
 *         &lt;element name="cchDiscountsList" type="{http://ericsson.com/services/ws_CMI_5/usagedatarecordsread}cchDiscountsListResponse" minOccurs="0"/>
 *         &lt;element name="csDiscountsList" type="{http://ericsson.com/services/ws_CMI_5/usagedatarecordsread}csDiscountsListResponse" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="summaryId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="summaryInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="entryDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="aggrRecordCounter" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="aggrPurpose" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="recordCategory" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="aggregationPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="aggregationPackageIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="saId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="saConsumerCoId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="saConsumerDirnum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="saPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="saDetailsList" type="{http://ericsson.com/services/ws_CMI_5/usagedatarecordsread}saDetailsListResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "outputListpartResponse", propOrder = {

})
@XmlRootElement(name = "outputListpartResponse")
public class OutputListpartResponse {

    protected Long cdrId;
    protected Long count;
    protected Long cdrSubId;
    protected BigInteger rerateSeqno;
    protected String rerateRecordType;
    protected Long rerateReasonId;
    protected Long udrBasepartId;
    protected Long udrChargepartId;
    protected Boolean billedInd;
    protected Boolean roamingInd;
    protected Long ctId;
    protected Long ctVsn;
    protected Long ceId;
    protected Long plId;
    protected String cpIdPub;
    protected Long csId;
    protected String csIdPub;
    protected BigInteger serviceCallId;
    protected BigInteger udrId;
    protected BigInteger navPoint;
    protected Long udrFileId;
    protected Long callId;
    protected Long origCdrId;
    protected Long tapSeqNum;
    protected Long rapSeqNum;
    protected String eqNumber;
    protected String eqClass;
    protected String switchAddr;
    protected String callingparty;
    protected String calledparty;
    protected String anonymcalledparty;
    protected String scuId;
    protected String priorityCode;
    protected String camelMscAddress;
    protected String camelRefNum;
    protected Long custUserProfileId;
    protected String thirdPartyInfo;
    protected String destination;
    protected Long invoiceno;
    protected String clirStatus;
    protected String chargingCharacteristics;
    protected String deviceNum;
    protected Long homePlCode;
    protected Long netElementNetworkCode;
    protected Long rpcode;
    protected String rpcodePub;
    protected Long rpVersion;
    protected Long spcode;
    protected String spcodePub;
    protected Long sncode;
    protected String sncodePub;
    protected String cellAddr;
    protected Double xfileNetRateIc;
    protected Money xfileNetRateIcAmount;
    protected Boolean reverseCharging;
    protected Long type;
    protected Long followUpCallType;
    protected String cdrGenerator;
    protected String remark;
    protected Double duration;
    protected Long uomCode;
    protected String uomCodePub;
    protected Double uplinkVolume;
    protected Long uplinkVolumeUmcode;
    protected Double downlinkVolume;
    protected Long downlinkVolumeUmcode;
    protected Double dataVolume;
    protected Long dataVolumeUmcode;
    protected Double messageVolume;
    protected Long messageVolumeUmcode;
    protected Double eventVolume;
    protected Long eventVolumeUmcode;
    protected Long gprsReqPrecedence;
    protected Long gprsReqReliability;
    protected Long gprsReqDelay;
    protected Long gprsReqPeakThroughput;
    protected Long gprsReqMeanThroughput;
    protected Long gprsNegPrecedence;
    protected Long gprsNegReliability;
    protected Long gprsNegDelay;
    protected Long gprsNegPeakThroughput;
    protected Long gprsNegMeanThroughput;
    protected Long gprsProfile;
    protected Long umtsReqTraffic;
    protected Long umtsReqMaxBitrateDown;
    protected Long umtsReqMaxBitrateUp;
    protected Long umtsReqSduErrRatio;
    protected Long umtsReqErrorneousSdu;
    protected Long umtsReqAllcRetnPrior;
    protected Long umtsReqDeliveryOrder;
    protected Long umtsReqTransferDelay;
    protected Long umtsReqMaxSduSize;
    protected Long umtsReqResidualBer;
    protected Long umtsReqHandlingPriority;
    protected Long umtsNegTraffic;
    protected Long umtsNegMaxBitrateDown;
    protected Long umtsNegMaxBitrateUp;
    protected Long umtsNegSduErrRatio;
    protected Long umtsNegErrorneousSdu;
    protected Long umtsNegAllcRetnPrior;
    protected Long umtsNegDeliveryOrder;
    protected Long umtsNegTransferDelay;
    protected Long umtsNegMaxSduSize;
    protected Long umtsNegResidualBer;
    protected Long umtsNegHandlingPriority;
    protected Long hscsdFnur;
    protected Long hscsdAiur;
    protected Long hscsdChannelsMax;
    protected Long hscsdChannelsUsed;
    protected Long hscsdChannelsCodingUsed;
    protected Long hscsdChannelsCodingAcc;
    protected Long hscsdInitParty;
    protected Long businessInfoCPFieldRef;
    protected Long businessInfoOPFieldRef;
    protected String tzname;
    protected Double xfileNetRate;
    protected Double xfileExternalCharge;
    protected String vasCode;
    protected String actionDesc;
    protected Long bsId;
    protected Long vpnCallType;
    protected String servedPdpAddress;
    protected String prepayInd;
    protected Boolean homeTerminatedInd;
    protected String result;
    protected Long bopPkgId;
    protected String bopPkgIdPub;
    protected Long bopPkgVers;
    protected Long bopPurposeId;
    protected String bopPurposeIdPub;
    protected String cashFlowDirection;
    protected Boolean bopAlternativeInd;
    protected Long altRpcode;
    protected String altRpcodePub;
    protected Long altSpcode;
    protected String altSpcodePub;
    protected Long altUsedRpcode;
    protected Long altUsedRpVersion;
    protected Long altUsedSpcode;
    protected String altUsedSpcodePub;
    protected Boolean bundlePurchase;
    protected Boolean bundleUsage;
    protected Long bundleId;
    protected String bundlePurchaseId;
    protected String chargeType;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar origStart;
    protected Double rfa;
    protected Double taxrate;
    protected Long rfaCurr;
    protected Money ratedFlatAmount;
    protected Money ratedTaxAmount;
    protected Double ratedVolume;
    protected Long ratedVolumeUom;
    protected Long pricingAlternativeId;
    protected String pricingAlternativeIdPub;
    protected String rateType;
    protected String ttname;
    protected Double effFreeAm;
    protected Long currencyId;
    protected String currencyIdPub;
    protected Money effDiscountedAmount;
    protected Double effExtTax;
    protected Money effExtTaxAmount;
    protected BigInteger effExtAmTaxed;
    protected BigInteger effExtTaxTaxed;
    protected Long umcode;
    protected String umcodePub;
    protected Long effRatV;
    protected Long effRatCl;
    protected Long effRoundV;
    protected FreeUnitsListResponse freeUnitsList;
    protected CchDiscountsListResponse cchDiscountsList;
    protected CsDiscountsListResponse csDiscountsList;
    protected Long coId;
    protected String coIdPub;
    protected Long summaryId;
    protected Boolean summaryInd;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar entryDate;
    protected Long aggrRecordCounter;
    protected String aggrPurpose;
    protected BigInteger recordCategory;
    protected Long aggregationPackageId;
    protected String aggregationPackageIdPub;
    protected String saId;
    protected Long saConsumerCoId;
    protected String saConsumerDirnum;
    protected Long saPackageId;
    protected SaDetailsListResponse saDetailsList;

    /**
     * Gets the value of the cdrId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCdrId() {
        return cdrId;
    }

    /**
     * Sets the value of the cdrId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCdrId(Long value) {
        this.cdrId = value;
    }

    /**
     * Gets the value of the count property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCount() {
        return count;
    }

    /**
     * Sets the value of the count property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCount(Long value) {
        this.count = value;
    }

    /**
     * Gets the value of the cdrSubId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCdrSubId() {
        return cdrSubId;
    }

    /**
     * Sets the value of the cdrSubId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCdrSubId(Long value) {
        this.cdrSubId = value;
    }

    /**
     * Gets the value of the rerateSeqno property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRerateSeqno() {
        return rerateSeqno;
    }

    /**
     * Sets the value of the rerateSeqno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRerateSeqno(BigInteger value) {
        this.rerateSeqno = value;
    }

    /**
     * Gets the value of the rerateRecordType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRerateRecordType() {
        return rerateRecordType;
    }

    /**
     * Sets the value of the rerateRecordType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRerateRecordType(String value) {
        this.rerateRecordType = value;
    }

    /**
     * Gets the value of the rerateReasonId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRerateReasonId() {
        return rerateReasonId;
    }

    /**
     * Sets the value of the rerateReasonId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRerateReasonId(Long value) {
        this.rerateReasonId = value;
    }

    /**
     * Gets the value of the udrBasepartId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUdrBasepartId() {
        return udrBasepartId;
    }

    /**
     * Sets the value of the udrBasepartId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUdrBasepartId(Long value) {
        this.udrBasepartId = value;
    }

    /**
     * Gets the value of the udrChargepartId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUdrChargepartId() {
        return udrChargepartId;
    }

    /**
     * Sets the value of the udrChargepartId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUdrChargepartId(Long value) {
        this.udrChargepartId = value;
    }

    /**
     * Gets the value of the billedInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isBilledInd() {
        return billedInd;
    }

    /**
     * Sets the value of the billedInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setBilledInd(Boolean value) {
        this.billedInd = value;
    }

    /**
     * Gets the value of the roamingInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRoamingInd() {
        return roamingInd;
    }

    /**
     * Sets the value of the roamingInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRoamingInd(Boolean value) {
        this.roamingInd = value;
    }

    /**
     * Gets the value of the ctId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCtId() {
        return ctId;
    }

    /**
     * Sets the value of the ctId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCtId(Long value) {
        this.ctId = value;
    }

    /**
     * Gets the value of the ctVsn property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCtVsn() {
        return ctVsn;
    }

    /**
     * Sets the value of the ctVsn property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCtVsn(Long value) {
        this.ctVsn = value;
    }

    /**
     * Gets the value of the ceId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCeId() {
        return ceId;
    }

    /**
     * Sets the value of the ceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCeId(Long value) {
        this.ceId = value;
    }

    /**
     * Gets the value of the plId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPlId() {
        return plId;
    }

    /**
     * Sets the value of the plId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPlId(Long value) {
        this.plId = value;
    }

    /**
     * Gets the value of the cpIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCpIdPub() {
        return cpIdPub;
    }

    /**
     * Sets the value of the cpIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCpIdPub(String value) {
        this.cpIdPub = value;
    }

    /**
     * Gets the value of the csId property.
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
     * Sets the value of the csId property.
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
     * Gets the value of the csIdPub property.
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
     * Sets the value of the csIdPub property.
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
     * Gets the value of the serviceCallId property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getServiceCallId() {
        return serviceCallId;
    }

    /**
     * Sets the value of the serviceCallId property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setServiceCallId(BigInteger value) {
        this.serviceCallId = value;
    }

    /**
     * Gets the value of the udrId property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getUdrId() {
        return udrId;
    }

    /**
     * Sets the value of the udrId property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setUdrId(BigInteger value) {
        this.udrId = value;
    }

    /**
     * Gets the value of the navPoint property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getNavPoint() {
        return navPoint;
    }

    /**
     * Sets the value of the navPoint property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setNavPoint(BigInteger value) {
        this.navPoint = value;
    }

    /**
     * Gets the value of the udrFileId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUdrFileId() {
        return udrFileId;
    }

    /**
     * Sets the value of the udrFileId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUdrFileId(Long value) {
        this.udrFileId = value;
    }

    /**
     * Gets the value of the callId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCallId() {
        return callId;
    }

    /**
     * Sets the value of the callId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCallId(Long value) {
        this.callId = value;
    }

    /**
     * Gets the value of the origCdrId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getOrigCdrId() {
        return origCdrId;
    }

    /**
     * Sets the value of the origCdrId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setOrigCdrId(Long value) {
        this.origCdrId = value;
    }

    /**
     * Gets the value of the tapSeqNum property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getTapSeqNum() {
        return tapSeqNum;
    }

    /**
     * Sets the value of the tapSeqNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setTapSeqNum(Long value) {
        this.tapSeqNum = value;
    }

    /**
     * Gets the value of the rapSeqNum property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRapSeqNum() {
        return rapSeqNum;
    }

    /**
     * Sets the value of the rapSeqNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRapSeqNum(Long value) {
        this.rapSeqNum = value;
    }

    /**
     * Gets the value of the eqNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEqNumber() {
        return eqNumber;
    }

    /**
     * Sets the value of the eqNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEqNumber(String value) {
        this.eqNumber = value;
    }

    /**
     * Gets the value of the eqClass property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEqClass() {
        return eqClass;
    }

    /**
     * Sets the value of the eqClass property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEqClass(String value) {
        this.eqClass = value;
    }

    /**
     * Gets the value of the switchAddr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSwitchAddr() {
        return switchAddr;
    }

    /**
     * Sets the value of the switchAddr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSwitchAddr(String value) {
        this.switchAddr = value;
    }

    /**
     * Gets the value of the callingparty property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCallingparty() {
        return callingparty;
    }

    /**
     * Sets the value of the callingparty property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCallingparty(String value) {
        this.callingparty = value;
    }

    /**
     * Gets the value of the calledparty property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCalledparty() {
        return calledparty;
    }

    /**
     * Sets the value of the calledparty property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCalledparty(String value) {
        this.calledparty = value;
    }

    /**
     * Gets the value of the anonymcalledparty property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAnonymcalledparty() {
        return anonymcalledparty;
    }

    /**
     * Sets the value of the anonymcalledparty property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAnonymcalledparty(String value) {
        this.anonymcalledparty = value;
    }

    /**
     * Gets the value of the scuId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getScuId() {
        return scuId;
    }

    /**
     * Sets the value of the scuId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setScuId(String value) {
        this.scuId = value;
    }

    /**
     * Gets the value of the priorityCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPriorityCode() {
        return priorityCode;
    }

    /**
     * Sets the value of the priorityCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPriorityCode(String value) {
        this.priorityCode = value;
    }

    /**
     * Gets the value of the camelMscAddress property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCamelMscAddress() {
        return camelMscAddress;
    }

    /**
     * Sets the value of the camelMscAddress property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCamelMscAddress(String value) {
        this.camelMscAddress = value;
    }

    /**
     * Gets the value of the camelRefNum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCamelRefNum() {
        return camelRefNum;
    }

    /**
     * Sets the value of the camelRefNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCamelRefNum(String value) {
        this.camelRefNum = value;
    }

    /**
     * Gets the value of the custUserProfileId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCustUserProfileId() {
        return custUserProfileId;
    }

    /**
     * Sets the value of the custUserProfileId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCustUserProfileId(Long value) {
        this.custUserProfileId = value;
    }

    /**
     * Gets the value of the thirdPartyInfo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getThirdPartyInfo() {
        return thirdPartyInfo;
    }

    /**
     * Sets the value of the thirdPartyInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setThirdPartyInfo(String value) {
        this.thirdPartyInfo = value;
    }

    /**
     * Gets the value of the destination property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDestination() {
        return destination;
    }

    /**
     * Sets the value of the destination property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDestination(String value) {
        this.destination = value;
    }

    /**
     * Gets the value of the invoiceno property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getInvoiceno() {
        return invoiceno;
    }

    /**
     * Sets the value of the invoiceno property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setInvoiceno(Long value) {
        this.invoiceno = value;
    }

    /**
     * Gets the value of the clirStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClirStatus() {
        return clirStatus;
    }

    /**
     * Sets the value of the clirStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClirStatus(String value) {
        this.clirStatus = value;
    }

    /**
     * Gets the value of the chargingCharacteristics property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargingCharacteristics() {
        return chargingCharacteristics;
    }

    /**
     * Sets the value of the chargingCharacteristics property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargingCharacteristics(String value) {
        this.chargingCharacteristics = value;
    }

    /**
     * Gets the value of the deviceNum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeviceNum() {
        return deviceNum;
    }

    /**
     * Sets the value of the deviceNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeviceNum(String value) {
        this.deviceNum = value;
    }

    /**
     * Gets the value of the homePlCode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHomePlCode() {
        return homePlCode;
    }

    /**
     * Sets the value of the homePlCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHomePlCode(Long value) {
        this.homePlCode = value;
    }

    /**
     * Gets the value of the netElementNetworkCode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getNetElementNetworkCode() {
        return netElementNetworkCode;
    }

    /**
     * Sets the value of the netElementNetworkCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setNetElementNetworkCode(Long value) {
        this.netElementNetworkCode = value;
    }

    /**
     * Gets the value of the rpcode property.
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
     * Sets the value of the rpcode property.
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
     * Gets the value of the rpcodePub property.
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
     * Sets the value of the rpcodePub property.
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
     * Gets the value of the rpVersion property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRpVersion() {
        return rpVersion;
    }

    /**
     * Sets the value of the rpVersion property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRpVersion(Long value) {
        this.rpVersion = value;
    }

    /**
     * Gets the value of the spcode property.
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
     * Sets the value of the spcode property.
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
     * Gets the value of the spcodePub property.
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
     * Sets the value of the spcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpcodePub(String value) {
        this.spcodePub = value;
    }

    /**
     * Gets the value of the sncode property.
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
     * Sets the value of the sncode property.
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
     * Gets the value of the sncodePub property.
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
     * Sets the value of the sncodePub property.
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
     * Gets the value of the cellAddr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCellAddr() {
        return cellAddr;
    }

    /**
     * Sets the value of the cellAddr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCellAddr(String value) {
        this.cellAddr = value;
    }

    /**
     * Gets the value of the xfileNetRateIc property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getXfileNetRateIc() {
        return xfileNetRateIc;
    }

    /**
     * Sets the value of the xfileNetRateIc property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setXfileNetRateIc(Double value) {
        this.xfileNetRateIc = value;
    }

    /**
     * Gets the value of the xfileNetRateIcAmount property.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getXfileNetRateIcAmount() {
        return xfileNetRateIcAmount;
    }

    /**
     * Sets the value of the xfileNetRateIcAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setXfileNetRateIcAmount(Money value) {
        this.xfileNetRateIcAmount = value;
    }

    /**
     * Gets the value of the reverseCharging property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isReverseCharging() {
        return reverseCharging;
    }

    /**
     * Sets the value of the reverseCharging property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setReverseCharging(Boolean value) {
        this.reverseCharging = value;
    }

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setType(Long value) {
        this.type = value;
    }

    /**
     * Gets the value of the followUpCallType property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFollowUpCallType() {
        return followUpCallType;
    }

    /**
     * Sets the value of the followUpCallType property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFollowUpCallType(Long value) {
        this.followUpCallType = value;
    }

    /**
     * Gets the value of the cdrGenerator property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCdrGenerator() {
        return cdrGenerator;
    }

    /**
     * Sets the value of the cdrGenerator property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCdrGenerator(String value) {
        this.cdrGenerator = value;
    }

    /**
     * Gets the value of the remark property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Sets the value of the remark property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemark(String value) {
        this.remark = value;
    }

    /**
     * Gets the value of the duration property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getDuration() {
        return duration;
    }

    /**
     * Sets the value of the duration property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setDuration(Double value) {
        this.duration = value;
    }

    /**
     * Gets the value of the uomCode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUomCode() {
        return uomCode;
    }

    /**
     * Sets the value of the uomCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUomCode(Long value) {
        this.uomCode = value;
    }

    /**
     * Gets the value of the uomCodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUomCodePub() {
        return uomCodePub;
    }

    /**
     * Sets the value of the uomCodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUomCodePub(String value) {
        this.uomCodePub = value;
    }

    /**
     * Gets the value of the uplinkVolume property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getUplinkVolume() {
        return uplinkVolume;
    }

    /**
     * Sets the value of the uplinkVolume property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setUplinkVolume(Double value) {
        this.uplinkVolume = value;
    }

    /**
     * Gets the value of the uplinkVolumeUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUplinkVolumeUmcode() {
        return uplinkVolumeUmcode;
    }

    /**
     * Sets the value of the uplinkVolumeUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUplinkVolumeUmcode(Long value) {
        this.uplinkVolumeUmcode = value;
    }

    /**
     * Gets the value of the downlinkVolume property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getDownlinkVolume() {
        return downlinkVolume;
    }

    /**
     * Sets the value of the downlinkVolume property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setDownlinkVolume(Double value) {
        this.downlinkVolume = value;
    }

    /**
     * Gets the value of the downlinkVolumeUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDownlinkVolumeUmcode() {
        return downlinkVolumeUmcode;
    }

    /**
     * Sets the value of the downlinkVolumeUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDownlinkVolumeUmcode(Long value) {
        this.downlinkVolumeUmcode = value;
    }

    /**
     * Gets the value of the dataVolume property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getDataVolume() {
        return dataVolume;
    }

    /**
     * Sets the value of the dataVolume property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setDataVolume(Double value) {
        this.dataVolume = value;
    }

    /**
     * Gets the value of the dataVolumeUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getDataVolumeUmcode() {
        return dataVolumeUmcode;
    }

    /**
     * Sets the value of the dataVolumeUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setDataVolumeUmcode(Long value) {
        this.dataVolumeUmcode = value;
    }

    /**
     * Gets the value of the messageVolume property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getMessageVolume() {
        return messageVolume;
    }

    /**
     * Sets the value of the messageVolume property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setMessageVolume(Double value) {
        this.messageVolume = value;
    }

    /**
     * Gets the value of the messageVolumeUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getMessageVolumeUmcode() {
        return messageVolumeUmcode;
    }

    /**
     * Sets the value of the messageVolumeUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setMessageVolumeUmcode(Long value) {
        this.messageVolumeUmcode = value;
    }

    /**
     * Gets the value of the eventVolume property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getEventVolume() {
        return eventVolume;
    }

    /**
     * Sets the value of the eventVolume property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setEventVolume(Double value) {
        this.eventVolume = value;
    }

    /**
     * Gets the value of the eventVolumeUmcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getEventVolumeUmcode() {
        return eventVolumeUmcode;
    }

    /**
     * Sets the value of the eventVolumeUmcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setEventVolumeUmcode(Long value) {
        this.eventVolumeUmcode = value;
    }

    /**
     * Gets the value of the gprsReqPrecedence property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsReqPrecedence() {
        return gprsReqPrecedence;
    }

    /**
     * Sets the value of the gprsReqPrecedence property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsReqPrecedence(Long value) {
        this.gprsReqPrecedence = value;
    }

    /**
     * Gets the value of the gprsReqReliability property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsReqReliability() {
        return gprsReqReliability;
    }

    /**
     * Sets the value of the gprsReqReliability property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsReqReliability(Long value) {
        this.gprsReqReliability = value;
    }

    /**
     * Gets the value of the gprsReqDelay property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsReqDelay() {
        return gprsReqDelay;
    }

    /**
     * Sets the value of the gprsReqDelay property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsReqDelay(Long value) {
        this.gprsReqDelay = value;
    }

    /**
     * Gets the value of the gprsReqPeakThroughput property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsReqPeakThroughput() {
        return gprsReqPeakThroughput;
    }

    /**
     * Sets the value of the gprsReqPeakThroughput property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsReqPeakThroughput(Long value) {
        this.gprsReqPeakThroughput = value;
    }

    /**
     * Gets the value of the gprsReqMeanThroughput property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsReqMeanThroughput() {
        return gprsReqMeanThroughput;
    }

    /**
     * Sets the value of the gprsReqMeanThroughput property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsReqMeanThroughput(Long value) {
        this.gprsReqMeanThroughput = value;
    }

    /**
     * Gets the value of the gprsNegPrecedence property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsNegPrecedence() {
        return gprsNegPrecedence;
    }

    /**
     * Sets the value of the gprsNegPrecedence property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsNegPrecedence(Long value) {
        this.gprsNegPrecedence = value;
    }

    /**
     * Gets the value of the gprsNegReliability property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsNegReliability() {
        return gprsNegReliability;
    }

    /**
     * Sets the value of the gprsNegReliability property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsNegReliability(Long value) {
        this.gprsNegReliability = value;
    }

    /**
     * Gets the value of the gprsNegDelay property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsNegDelay() {
        return gprsNegDelay;
    }

    /**
     * Sets the value of the gprsNegDelay property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsNegDelay(Long value) {
        this.gprsNegDelay = value;
    }

    /**
     * Gets the value of the gprsNegPeakThroughput property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsNegPeakThroughput() {
        return gprsNegPeakThroughput;
    }

    /**
     * Sets the value of the gprsNegPeakThroughput property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsNegPeakThroughput(Long value) {
        this.gprsNegPeakThroughput = value;
    }

    /**
     * Gets the value of the gprsNegMeanThroughput property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsNegMeanThroughput() {
        return gprsNegMeanThroughput;
    }

    /**
     * Sets the value of the gprsNegMeanThroughput property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsNegMeanThroughput(Long value) {
        this.gprsNegMeanThroughput = value;
    }

    /**
     * Gets the value of the gprsProfile property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getGprsProfile() {
        return gprsProfile;
    }

    /**
     * Sets the value of the gprsProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setGprsProfile(Long value) {
        this.gprsProfile = value;
    }

    /**
     * Gets the value of the umtsReqTraffic property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqTraffic() {
        return umtsReqTraffic;
    }

    /**
     * Sets the value of the umtsReqTraffic property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqTraffic(Long value) {
        this.umtsReqTraffic = value;
    }

    /**
     * Gets the value of the umtsReqMaxBitrateDown property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqMaxBitrateDown() {
        return umtsReqMaxBitrateDown;
    }

    /**
     * Sets the value of the umtsReqMaxBitrateDown property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqMaxBitrateDown(Long value) {
        this.umtsReqMaxBitrateDown = value;
    }

    /**
     * Gets the value of the umtsReqMaxBitrateUp property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqMaxBitrateUp() {
        return umtsReqMaxBitrateUp;
    }

    /**
     * Sets the value of the umtsReqMaxBitrateUp property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqMaxBitrateUp(Long value) {
        this.umtsReqMaxBitrateUp = value;
    }

    /**
     * Gets the value of the umtsReqSduErrRatio property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqSduErrRatio() {
        return umtsReqSduErrRatio;
    }

    /**
     * Sets the value of the umtsReqSduErrRatio property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqSduErrRatio(Long value) {
        this.umtsReqSduErrRatio = value;
    }

    /**
     * Gets the value of the umtsReqErrorneousSdu property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqErrorneousSdu() {
        return umtsReqErrorneousSdu;
    }

    /**
     * Sets the value of the umtsReqErrorneousSdu property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqErrorneousSdu(Long value) {
        this.umtsReqErrorneousSdu = value;
    }

    /**
     * Gets the value of the umtsReqAllcRetnPrior property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqAllcRetnPrior() {
        return umtsReqAllcRetnPrior;
    }

    /**
     * Sets the value of the umtsReqAllcRetnPrior property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqAllcRetnPrior(Long value) {
        this.umtsReqAllcRetnPrior = value;
    }

    /**
     * Gets the value of the umtsReqDeliveryOrder property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqDeliveryOrder() {
        return umtsReqDeliveryOrder;
    }

    /**
     * Sets the value of the umtsReqDeliveryOrder property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqDeliveryOrder(Long value) {
        this.umtsReqDeliveryOrder = value;
    }

    /**
     * Gets the value of the umtsReqTransferDelay property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqTransferDelay() {
        return umtsReqTransferDelay;
    }

    /**
     * Sets the value of the umtsReqTransferDelay property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqTransferDelay(Long value) {
        this.umtsReqTransferDelay = value;
    }

    /**
     * Gets the value of the umtsReqMaxSduSize property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqMaxSduSize() {
        return umtsReqMaxSduSize;
    }

    /**
     * Sets the value of the umtsReqMaxSduSize property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqMaxSduSize(Long value) {
        this.umtsReqMaxSduSize = value;
    }

    /**
     * Gets the value of the umtsReqResidualBer property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqResidualBer() {
        return umtsReqResidualBer;
    }

    /**
     * Sets the value of the umtsReqResidualBer property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqResidualBer(Long value) {
        this.umtsReqResidualBer = value;
    }

    /**
     * Gets the value of the umtsReqHandlingPriority property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsReqHandlingPriority() {
        return umtsReqHandlingPriority;
    }

    /**
     * Sets the value of the umtsReqHandlingPriority property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsReqHandlingPriority(Long value) {
        this.umtsReqHandlingPriority = value;
    }

    /**
     * Gets the value of the umtsNegTraffic property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegTraffic() {
        return umtsNegTraffic;
    }

    /**
     * Sets the value of the umtsNegTraffic property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegTraffic(Long value) {
        this.umtsNegTraffic = value;
    }

    /**
     * Gets the value of the umtsNegMaxBitrateDown property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegMaxBitrateDown() {
        return umtsNegMaxBitrateDown;
    }

    /**
     * Sets the value of the umtsNegMaxBitrateDown property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegMaxBitrateDown(Long value) {
        this.umtsNegMaxBitrateDown = value;
    }

    /**
     * Gets the value of the umtsNegMaxBitrateUp property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegMaxBitrateUp() {
        return umtsNegMaxBitrateUp;
    }

    /**
     * Sets the value of the umtsNegMaxBitrateUp property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegMaxBitrateUp(Long value) {
        this.umtsNegMaxBitrateUp = value;
    }

    /**
     * Gets the value of the umtsNegSduErrRatio property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegSduErrRatio() {
        return umtsNegSduErrRatio;
    }

    /**
     * Sets the value of the umtsNegSduErrRatio property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegSduErrRatio(Long value) {
        this.umtsNegSduErrRatio = value;
    }

    /**
     * Gets the value of the umtsNegErrorneousSdu property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegErrorneousSdu() {
        return umtsNegErrorneousSdu;
    }

    /**
     * Sets the value of the umtsNegErrorneousSdu property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegErrorneousSdu(Long value) {
        this.umtsNegErrorneousSdu = value;
    }

    /**
     * Gets the value of the umtsNegAllcRetnPrior property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegAllcRetnPrior() {
        return umtsNegAllcRetnPrior;
    }

    /**
     * Sets the value of the umtsNegAllcRetnPrior property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegAllcRetnPrior(Long value) {
        this.umtsNegAllcRetnPrior = value;
    }

    /**
     * Gets the value of the umtsNegDeliveryOrder property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegDeliveryOrder() {
        return umtsNegDeliveryOrder;
    }

    /**
     * Sets the value of the umtsNegDeliveryOrder property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegDeliveryOrder(Long value) {
        this.umtsNegDeliveryOrder = value;
    }

    /**
     * Gets the value of the umtsNegTransferDelay property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegTransferDelay() {
        return umtsNegTransferDelay;
    }

    /**
     * Sets the value of the umtsNegTransferDelay property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegTransferDelay(Long value) {
        this.umtsNegTransferDelay = value;
    }

    /**
     * Gets the value of the umtsNegMaxSduSize property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegMaxSduSize() {
        return umtsNegMaxSduSize;
    }

    /**
     * Sets the value of the umtsNegMaxSduSize property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegMaxSduSize(Long value) {
        this.umtsNegMaxSduSize = value;
    }

    /**
     * Gets the value of the umtsNegResidualBer property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegResidualBer() {
        return umtsNegResidualBer;
    }

    /**
     * Sets the value of the umtsNegResidualBer property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegResidualBer(Long value) {
        this.umtsNegResidualBer = value;
    }

    /**
     * Gets the value of the umtsNegHandlingPriority property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmtsNegHandlingPriority() {
        return umtsNegHandlingPriority;
    }

    /**
     * Sets the value of the umtsNegHandlingPriority property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmtsNegHandlingPriority(Long value) {
        this.umtsNegHandlingPriority = value;
    }

    /**
     * Gets the value of the hscsdFnur property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHscsdFnur() {
        return hscsdFnur;
    }

    /**
     * Sets the value of the hscsdFnur property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHscsdFnur(Long value) {
        this.hscsdFnur = value;
    }

    /**
     * Gets the value of the hscsdAiur property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHscsdAiur() {
        return hscsdAiur;
    }

    /**
     * Sets the value of the hscsdAiur property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHscsdAiur(Long value) {
        this.hscsdAiur = value;
    }

    /**
     * Gets the value of the hscsdChannelsMax property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHscsdChannelsMax() {
        return hscsdChannelsMax;
    }

    /**
     * Sets the value of the hscsdChannelsMax property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHscsdChannelsMax(Long value) {
        this.hscsdChannelsMax = value;
    }

    /**
     * Gets the value of the hscsdChannelsUsed property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHscsdChannelsUsed() {
        return hscsdChannelsUsed;
    }

    /**
     * Sets the value of the hscsdChannelsUsed property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHscsdChannelsUsed(Long value) {
        this.hscsdChannelsUsed = value;
    }

    /**
     * Gets the value of the hscsdChannelsCodingUsed property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHscsdChannelsCodingUsed() {
        return hscsdChannelsCodingUsed;
    }

    /**
     * Sets the value of the hscsdChannelsCodingUsed property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHscsdChannelsCodingUsed(Long value) {
        this.hscsdChannelsCodingUsed = value;
    }

    /**
     * Gets the value of the hscsdChannelsCodingAcc property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHscsdChannelsCodingAcc() {
        return hscsdChannelsCodingAcc;
    }

    /**
     * Sets the value of the hscsdChannelsCodingAcc property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHscsdChannelsCodingAcc(Long value) {
        this.hscsdChannelsCodingAcc = value;
    }

    /**
     * Gets the value of the hscsdInitParty property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getHscsdInitParty() {
        return hscsdInitParty;
    }

    /**
     * Sets the value of the hscsdInitParty property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setHscsdInitParty(Long value) {
        this.hscsdInitParty = value;
    }

    /**
     * Gets the value of the businessInfoCPFieldRef property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBusinessInfoCPFieldRef() {
        return businessInfoCPFieldRef;
    }

    /**
     * Sets the value of the businessInfoCPFieldRef property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBusinessInfoCPFieldRef(Long value) {
        this.businessInfoCPFieldRef = value;
    }

    /**
     * Gets the value of the businessInfoOPFieldRef property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBusinessInfoOPFieldRef() {
        return businessInfoOPFieldRef;
    }

    /**
     * Sets the value of the businessInfoOPFieldRef property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBusinessInfoOPFieldRef(Long value) {
        this.businessInfoOPFieldRef = value;
    }

    /**
     * Gets the value of the tzname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTzname() {
        return tzname;
    }

    /**
     * Sets the value of the tzname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTzname(String value) {
        this.tzname = value;
    }

    /**
     * Gets the value of the xfileNetRate property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getXfileNetRate() {
        return xfileNetRate;
    }

    /**
     * Sets the value of the xfileNetRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setXfileNetRate(Double value) {
        this.xfileNetRate = value;
    }

    /**
     * Gets the value of the xfileExternalCharge property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getXfileExternalCharge() {
        return xfileExternalCharge;
    }

    /**
     * Sets the value of the xfileExternalCharge property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setXfileExternalCharge(Double value) {
        this.xfileExternalCharge = value;
    }

    /**
     * Gets the value of the vasCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVasCode() {
        return vasCode;
    }

    /**
     * Sets the value of the vasCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVasCode(String value) {
        this.vasCode = value;
    }

    /**
     * Gets the value of the actionDesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActionDesc() {
        return actionDesc;
    }

    /**
     * Sets the value of the actionDesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActionDesc(String value) {
        this.actionDesc = value;
    }

    /**
     * Gets the value of the bsId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBsId() {
        return bsId;
    }

    /**
     * Sets the value of the bsId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBsId(Long value) {
        this.bsId = value;
    }

    /**
     * Gets the value of the vpnCallType property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getVpnCallType() {
        return vpnCallType;
    }

    /**
     * Sets the value of the vpnCallType property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setVpnCallType(Long value) {
        this.vpnCallType = value;
    }

    /**
     * Gets the value of the servedPdpAddress property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServedPdpAddress() {
        return servedPdpAddress;
    }

    /**
     * Sets the value of the servedPdpAddress property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServedPdpAddress(String value) {
        this.servedPdpAddress = value;
    }

    /**
     * Gets the value of the prepayInd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrepayInd() {
        return prepayInd;
    }

    /**
     * Sets the value of the prepayInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrepayInd(String value) {
        this.prepayInd = value;
    }

    /**
     * Gets the value of the homeTerminatedInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isHomeTerminatedInd() {
        return homeTerminatedInd;
    }

    /**
     * Sets the value of the homeTerminatedInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setHomeTerminatedInd(Boolean value) {
        this.homeTerminatedInd = value;
    }

    /**
     * Gets the value of the result property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResult() {
        return result;
    }

    /**
     * Sets the value of the result property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResult(String value) {
        this.result = value;
    }

    /**
     * Gets the value of the bopPkgId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBopPkgId() {
        return bopPkgId;
    }

    /**
     * Sets the value of the bopPkgId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBopPkgId(Long value) {
        this.bopPkgId = value;
    }

    /**
     * Gets the value of the bopPkgIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBopPkgIdPub() {
        return bopPkgIdPub;
    }

    /**
     * Sets the value of the bopPkgIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBopPkgIdPub(String value) {
        this.bopPkgIdPub = value;
    }

    /**
     * Gets the value of the bopPkgVers property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBopPkgVers() {
        return bopPkgVers;
    }

    /**
     * Sets the value of the bopPkgVers property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBopPkgVers(Long value) {
        this.bopPkgVers = value;
    }

    /**
     * Gets the value of the bopPurposeId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBopPurposeId() {
        return bopPurposeId;
    }

    /**
     * Sets the value of the bopPurposeId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBopPurposeId(Long value) {
        this.bopPurposeId = value;
    }

    /**
     * Gets the value of the bopPurposeIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBopPurposeIdPub() {
        return bopPurposeIdPub;
    }

    /**
     * Sets the value of the bopPurposeIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBopPurposeIdPub(String value) {
        this.bopPurposeIdPub = value;
    }

    /**
     * Gets the value of the cashFlowDirection property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCashFlowDirection() {
        return cashFlowDirection;
    }

    /**
     * Sets the value of the cashFlowDirection property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCashFlowDirection(String value) {
        this.cashFlowDirection = value;
    }

    /**
     * Gets the value of the bopAlternativeInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isBopAlternativeInd() {
        return bopAlternativeInd;
    }

    /**
     * Sets the value of the bopAlternativeInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setBopAlternativeInd(Boolean value) {
        this.bopAlternativeInd = value;
    }

    /**
     * Gets the value of the altRpcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAltRpcode() {
        return altRpcode;
    }

    /**
     * Sets the value of the altRpcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAltRpcode(Long value) {
        this.altRpcode = value;
    }

    /**
     * Gets the value of the altRpcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAltRpcodePub() {
        return altRpcodePub;
    }

    /**
     * Sets the value of the altRpcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAltRpcodePub(String value) {
        this.altRpcodePub = value;
    }

    /**
     * Gets the value of the altSpcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAltSpcode() {
        return altSpcode;
    }

    /**
     * Sets the value of the altSpcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAltSpcode(Long value) {
        this.altSpcode = value;
    }

    /**
     * Gets the value of the altSpcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAltSpcodePub() {
        return altSpcodePub;
    }

    /**
     * Sets the value of the altSpcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAltSpcodePub(String value) {
        this.altSpcodePub = value;
    }

    /**
     * Gets the value of the altUsedRpcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAltUsedRpcode() {
        return altUsedRpcode;
    }

    /**
     * Sets the value of the altUsedRpcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAltUsedRpcode(Long value) {
        this.altUsedRpcode = value;
    }

    /**
     * Gets the value of the altUsedRpVersion property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAltUsedRpVersion() {
        return altUsedRpVersion;
    }

    /**
     * Sets the value of the altUsedRpVersion property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAltUsedRpVersion(Long value) {
        this.altUsedRpVersion = value;
    }

    /**
     * Gets the value of the altUsedSpcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAltUsedSpcode() {
        return altUsedSpcode;
    }

    /**
     * Sets the value of the altUsedSpcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAltUsedSpcode(Long value) {
        this.altUsedSpcode = value;
    }

    /**
     * Gets the value of the altUsedSpcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAltUsedSpcodePub() {
        return altUsedSpcodePub;
    }

    /**
     * Sets the value of the altUsedSpcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAltUsedSpcodePub(String value) {
        this.altUsedSpcodePub = value;
    }

    /**
     * Gets the value of the bundlePurchase property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isBundlePurchase() {
        return bundlePurchase;
    }

    /**
     * Sets the value of the bundlePurchase property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setBundlePurchase(Boolean value) {
        this.bundlePurchase = value;
    }

    /**
     * Gets the value of the bundleUsage property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isBundleUsage() {
        return bundleUsage;
    }

    /**
     * Sets the value of the bundleUsage property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setBundleUsage(Boolean value) {
        this.bundleUsage = value;
    }

    /**
     * Gets the value of the bundleId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBundleId() {
        return bundleId;
    }

    /**
     * Sets the value of the bundleId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBundleId(Long value) {
        this.bundleId = value;
    }

    /**
     * Gets the value of the bundlePurchaseId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBundlePurchaseId() {
        return bundlePurchaseId;
    }

    /**
     * Sets the value of the bundlePurchaseId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBundlePurchaseId(String value) {
        this.bundlePurchaseId = value;
    }

    /**
     * Gets the value of the chargeType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargeType() {
        return chargeType;
    }

    /**
     * Sets the value of the chargeType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargeType(String value) {
        this.chargeType = value;
    }

    /**
     * Gets the value of the origStart property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getOrigStart() {
        return origStart;
    }

    /**
     * Sets the value of the origStart property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setOrigStart(XMLGregorianCalendar value) {
        this.origStart = value;
    }

    /**
     * Gets the value of the rfa property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getRfa() {
        return rfa;
    }

    /**
     * Sets the value of the rfa property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setRfa(Double value) {
        this.rfa = value;
    }

    /**
     * Gets the value of the taxrate property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getTaxrate() {
        return taxrate;
    }

    /**
     * Sets the value of the taxrate property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setTaxrate(Double value) {
        this.taxrate = value;
    }

    /**
     * Gets the value of the rfaCurr property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRfaCurr() {
        return rfaCurr;
    }

    /**
     * Sets the value of the rfaCurr property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRfaCurr(Long value) {
        this.rfaCurr = value;
    }

    /**
     * Gets the value of the ratedFlatAmount property.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getRatedFlatAmount() {
        return ratedFlatAmount;
    }

    /**
     * Sets the value of the ratedFlatAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setRatedFlatAmount(Money value) {
        this.ratedFlatAmount = value;
    }

    /**
     * Gets the value of the ratedTaxAmount property.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getRatedTaxAmount() {
        return ratedTaxAmount;
    }

    /**
     * Sets the value of the ratedTaxAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setRatedTaxAmount(Money value) {
        this.ratedTaxAmount = value;
    }

    /**
     * Gets the value of the ratedVolume property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getRatedVolume() {
        return ratedVolume;
    }

    /**
     * Sets the value of the ratedVolume property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setRatedVolume(Double value) {
        this.ratedVolume = value;
    }

    /**
     * Gets the value of the ratedVolumeUom property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getRatedVolumeUom() {
        return ratedVolumeUom;
    }

    /**
     * Sets the value of the ratedVolumeUom property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setRatedVolumeUom(Long value) {
        this.ratedVolumeUom = value;
    }

    /**
     * Gets the value of the pricingAlternativeId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getPricingAlternativeId() {
        return pricingAlternativeId;
    }

    /**
     * Sets the value of the pricingAlternativeId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setPricingAlternativeId(Long value) {
        this.pricingAlternativeId = value;
    }

    /**
     * Gets the value of the pricingAlternativeIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPricingAlternativeIdPub() {
        return pricingAlternativeIdPub;
    }

    /**
     * Sets the value of the pricingAlternativeIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPricingAlternativeIdPub(String value) {
        this.pricingAlternativeIdPub = value;
    }

    /**
     * Gets the value of the rateType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRateType() {
        return rateType;
    }

    /**
     * Sets the value of the rateType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRateType(String value) {
        this.rateType = value;
    }

    /**
     * Gets the value of the ttname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTtname() {
        return ttname;
    }

    /**
     * Sets the value of the ttname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTtname(String value) {
        this.ttname = value;
    }

    /**
     * Gets the value of the effFreeAm property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getEffFreeAm() {
        return effFreeAm;
    }

    /**
     * Sets the value of the effFreeAm property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setEffFreeAm(Double value) {
        this.effFreeAm = value;
    }

    /**
     * Gets the value of the currencyId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCurrencyId() {
        return currencyId;
    }

    /**
     * Sets the value of the currencyId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCurrencyId(Long value) {
        this.currencyId = value;
    }

    /**
     * Gets the value of the currencyIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrencyIdPub() {
        return currencyIdPub;
    }

    /**
     * Sets the value of the currencyIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrencyIdPub(String value) {
        this.currencyIdPub = value;
    }

    /**
     * Gets the value of the effDiscountedAmount property.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getEffDiscountedAmount() {
        return effDiscountedAmount;
    }

    /**
     * Sets the value of the effDiscountedAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setEffDiscountedAmount(Money value) {
        this.effDiscountedAmount = value;
    }

    /**
     * Gets the value of the effExtTax property.
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getEffExtTax() {
        return effExtTax;
    }

    /**
     * Sets the value of the effExtTax property.
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setEffExtTax(Double value) {
        this.effExtTax = value;
    }

    /**
     * Gets the value of the effExtTaxAmount property.
     * 
     * @return
     *     possible object is
     *     {@link Money }
     *     
     */
    public Money getEffExtTaxAmount() {
        return effExtTaxAmount;
    }

    /**
     * Sets the value of the effExtTaxAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link Money }
     *     
     */
    public void setEffExtTaxAmount(Money value) {
        this.effExtTaxAmount = value;
    }

    /**
     * Gets the value of the effExtAmTaxed property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getEffExtAmTaxed() {
        return effExtAmTaxed;
    }

    /**
     * Sets the value of the effExtAmTaxed property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setEffExtAmTaxed(BigInteger value) {
        this.effExtAmTaxed = value;
    }

    /**
     * Gets the value of the effExtTaxTaxed property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getEffExtTaxTaxed() {
        return effExtTaxTaxed;
    }

    /**
     * Sets the value of the effExtTaxTaxed property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setEffExtTaxTaxed(BigInteger value) {
        this.effExtTaxTaxed = value;
    }

    /**
     * Gets the value of the umcode property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUmcode() {
        return umcode;
    }

    /**
     * Sets the value of the umcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUmcode(Long value) {
        this.umcode = value;
    }

    /**
     * Gets the value of the umcodePub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUmcodePub() {
        return umcodePub;
    }

    /**
     * Sets the value of the umcodePub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUmcodePub(String value) {
        this.umcodePub = value;
    }

    /**
     * Gets the value of the effRatV property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getEffRatV() {
        return effRatV;
    }

    /**
     * Sets the value of the effRatV property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setEffRatV(Long value) {
        this.effRatV = value;
    }

    /**
     * Gets the value of the effRatCl property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getEffRatCl() {
        return effRatCl;
    }

    /**
     * Sets the value of the effRatCl property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setEffRatCl(Long value) {
        this.effRatCl = value;
    }

    /**
     * Gets the value of the effRoundV property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getEffRoundV() {
        return effRoundV;
    }

    /**
     * Sets the value of the effRoundV property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setEffRoundV(Long value) {
        this.effRoundV = value;
    }

    /**
     * Gets the value of the freeUnitsList property.
     * 
     * @return
     *     possible object is
     *     {@link FreeUnitsListResponse }
     *     
     */
    public FreeUnitsListResponse getFreeUnitsList() {
        return freeUnitsList;
    }

    /**
     * Sets the value of the freeUnitsList property.
     * 
     * @param value
     *     allowed object is
     *     {@link FreeUnitsListResponse }
     *     
     */
    public void setFreeUnitsList(FreeUnitsListResponse value) {
        this.freeUnitsList = value;
    }

    /**
     * Gets the value of the cchDiscountsList property.
     * 
     * @return
     *     possible object is
     *     {@link CchDiscountsListResponse }
     *     
     */
    public CchDiscountsListResponse getCchDiscountsList() {
        return cchDiscountsList;
    }

    /**
     * Sets the value of the cchDiscountsList property.
     * 
     * @param value
     *     allowed object is
     *     {@link CchDiscountsListResponse }
     *     
     */
    public void setCchDiscountsList(CchDiscountsListResponse value) {
        this.cchDiscountsList = value;
    }

    /**
     * Gets the value of the csDiscountsList property.
     * 
     * @return
     *     possible object is
     *     {@link CsDiscountsListResponse }
     *     
     */
    public CsDiscountsListResponse getCsDiscountsList() {
        return csDiscountsList;
    }

    /**
     * Sets the value of the csDiscountsList property.
     * 
     * @param value
     *     allowed object is
     *     {@link CsDiscountsListResponse }
     *     
     */
    public void setCsDiscountsList(CsDiscountsListResponse value) {
        this.csDiscountsList = value;
    }

    /**
     * Gets the value of the coId property.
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
     * Sets the value of the coId property.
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
     * Gets the value of the coIdPub property.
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
     * Sets the value of the coIdPub property.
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
     * Gets the value of the summaryId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSummaryId() {
        return summaryId;
    }

    /**
     * Sets the value of the summaryId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSummaryId(Long value) {
        this.summaryId = value;
    }

    /**
     * Gets the value of the summaryInd property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSummaryInd() {
        return summaryInd;
    }

    /**
     * Sets the value of the summaryInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSummaryInd(Boolean value) {
        this.summaryInd = value;
    }

    /**
     * Gets the value of the entryDate property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEntryDate() {
        return entryDate;
    }

    /**
     * Sets the value of the entryDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEntryDate(XMLGregorianCalendar value) {
        this.entryDate = value;
    }

    /**
     * Gets the value of the aggrRecordCounter property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAggrRecordCounter() {
        return aggrRecordCounter;
    }

    /**
     * Sets the value of the aggrRecordCounter property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAggrRecordCounter(Long value) {
        this.aggrRecordCounter = value;
    }

    /**
     * Gets the value of the aggrPurpose property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAggrPurpose() {
        return aggrPurpose;
    }

    /**
     * Sets the value of the aggrPurpose property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAggrPurpose(String value) {
        this.aggrPurpose = value;
    }

    /**
     * Gets the value of the recordCategory property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRecordCategory() {
        return recordCategory;
    }

    /**
     * Sets the value of the recordCategory property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRecordCategory(BigInteger value) {
        this.recordCategory = value;
    }

    /**
     * Gets the value of the aggregationPackageId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAggregationPackageId() {
        return aggregationPackageId;
    }

    /**
     * Sets the value of the aggregationPackageId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAggregationPackageId(Long value) {
        this.aggregationPackageId = value;
    }

    /**
     * Gets the value of the aggregationPackageIdPub property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAggregationPackageIdPub() {
        return aggregationPackageIdPub;
    }

    /**
     * Sets the value of the aggregationPackageIdPub property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAggregationPackageIdPub(String value) {
        this.aggregationPackageIdPub = value;
    }

    /**
     * Gets the value of the saId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSaId() {
        return saId;
    }

    /**
     * Sets the value of the saId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSaId(String value) {
        this.saId = value;
    }

    /**
     * Gets the value of the saConsumerCoId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSaConsumerCoId() {
        return saConsumerCoId;
    }

    /**
     * Sets the value of the saConsumerCoId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSaConsumerCoId(Long value) {
        this.saConsumerCoId = value;
    }

    /**
     * Gets the value of the saConsumerDirnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSaConsumerDirnum() {
        return saConsumerDirnum;
    }

    /**
     * Sets the value of the saConsumerDirnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSaConsumerDirnum(String value) {
        this.saConsumerDirnum = value;
    }

    /**
     * Gets the value of the saPackageId property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSaPackageId() {
        return saPackageId;
    }

    /**
     * Sets the value of the saPackageId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSaPackageId(Long value) {
        this.saPackageId = value;
    }

    /**
     * Gets the value of the saDetailsList property.
     * 
     * @return
     *     possible object is
     *     {@link SaDetailsListResponse }
     *     
     */
    public SaDetailsListResponse getSaDetailsList() {
        return saDetailsList;
    }

    /**
     * Sets the value of the saDetailsList property.
     * 
     * @param value
     *     allowed object is
     *     {@link SaDetailsListResponse }
     *     
     */
    public void setSaDetailsList(SaDetailsListResponse value) {
        this.saDetailsList = value;
    }

}
