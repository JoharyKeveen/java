package com.client.lib.impl.input;

import java.util.Date;
import java.util.HashMap;

public class UpdateBalanceAndDateInput extends CommonAIRInput {

	private HashMap dedicatedAccountUpdateInformation;

	public UpdateBalanceAndDateInput() {
		this.params = new HashMap();
		this.dedicatedAccountUpdateInformation = new HashMap();
	}

	/**
     * Définit la valeur de la propriété originNodeType.
	 *
	 * @param originNodeType
	 *      allowed object is
     *      {@link String}
     *
	 */
	public void setOriginNodeType(String originNodeType) {
		this.params.put("originNodeType", originNodeType);
	}

    /**
     * Définit la valeur de la propriété originHostName.
     *
     * @param originHostName
     *      allowed object is
     *      {@link String}
     */
	public void setOriginHostName(String originHostName) {
		this.params.put("originHostName", originHostName);
	}

    /**
     * Définit la valeur de la propriété originTransactionId.
     *
     * @param originTransactionId
     *      allowed object is
     *      {@link String}
     */
	public void setOriginTransactionId(String originTransactionId) {
		this.params.put("originTransactionID", originTransactionId);
	}

    /**
     * Définit la valeur de la propriété originTimeStamp.
     *
     * @param supervisionExpiryDate
     *      allowed object is
     *      {@link Date}
     */
	public void setSupervisionExpiryDate(Date supervisionExpiryDate) {
		this.params.put("supervisionExpiryDate", supervisionExpiryDate);
	}

	/**
	 * Définit la valeur de la propriété originTimeStamp.
	 *
	 * @param serviceFeeExpiryDate
	 *      allowed object is
	 *      {@link Date}
	 */
	public void setServiceFeeExpiryDate(Date serviceFeeExpiryDate) {
		this.params.put("serviceFeeExpiryDate", serviceFeeExpiryDate);
	}

	/**
	 * Définit la valeur de la propriété originTimeStamp.
	 *
	 * @param originTimeStamp
	 *      allowed object is
	 *      {@link Date}
	 */
	public void setOriginTimeStamp(Date originTimeStamp) {
		this.params.put("originTimeStamp", originTimeStamp);
	}

    /**
     *  Définit la valeur de la propriété subscriberNumber.
     *
     * @param subscriberNumber
     *      allowed object is
     *      {@link String}
     */
	public void setSubscriberNumber(String subscriberNumber) {
		this.params.put("subscriberNumber", subscriberNumber);
	}

    /**
     * Définit la valeur de la propriété dedicatedAccountId.
     *
     * @param dedicatedAccountId
     *      allowed object is
     *      {@link Integer}
     */
	public void setDedicatedAccountId(Integer dedicatedAccountId) {
		this.dedicatedAccountUpdateInformation.put("dedicatedAccountID", dedicatedAccountId);
	}

	/**
	 * Définit la valeur de la propriété dedicatedAccountId.
	 *
	 * @param creditClearancePeriod
	 *      allowed object is
	 *      {@link Integer}
	 */
	public void setCreditClearancePeriod(Integer creditClearancePeriod) {
		this.dedicatedAccountUpdateInformation.put("creditClearancePeriod", creditClearancePeriod);
	}

	/**
	 * Définit la valeur de la propriété dedicatedAccountId.
	 *
	 * @param serviceRemovalPeriod
	 *      allowed object is
	 *      {@link Integer}
	 */
	public void setServiceRemovalPeriod(Integer serviceRemovalPeriod) {
		this.dedicatedAccountUpdateInformation.put("serviceRemovalPeriod", serviceRemovalPeriod);
	}

    /**
     * Définit la valeur de la propriété adjustementAmountRelative1.
     *
     * @param adjustmentAmountRelative
     *      allowed object is
     *      {@link String}
     */
	public void setAdjustmentAmountRelative1(String adjustmentAmountRelative) {
		this.params.put("adjustmentAmountRelative", adjustmentAmountRelative);
	}

    /**
     * Définit la valeur de la propriété adjustementAmountRelative2.
     *
     * @param adjustmentAmountRelative
     *      allowed object is
     *      {@link String}
     */
	public void setAdjustmentAmountRelative2(String adjustmentAmountRelative) {
		this.dedicatedAccountUpdateInformation.put("adjustmentAmountRelative", adjustmentAmountRelative);
	}

    /**
     * Définit la valeur de la propriété dedicatedAccountUnitType.
     *
     * @param dedicatedAccountUnitType
     *      allowed object is
     *      {@link Integer}
     */
	public void setDedicatedAccountUnitType(Integer dedicatedAccountUnitType) {
		this.dedicatedAccountUpdateInformation.put("dedicatedAccountUnitType", dedicatedAccountUnitType);
	}

    /**
     * Définit la valeur de la propriété dedicatedAccountUpdateInfo.
     *
     * @param dedicatedAccountUpdateInfo
     *      allowed object is
     *      {@link Object[]}
     */
	public void setDedicatedAccountUpdateInformation(Object[] dedicatedAccountUpdateInfo) {
		this.params.put("dedicatedAccountUpdateInformation", dedicatedAccountUpdateInfo);
	}

    /**
     * Définit la valeur de la propriété transactionCurrency.
     *
     * @param transactionCurrency
     *      allowed object is
     *      {@link String}
     */
	public void setTransactionCurrency(String transactionCurrency) {
		this.params.put("transactionCurrency", transactionCurrency);
	}

    /**
     *
     * @return
     *      possible object is
     *         {@link HashMap}
     */
	public HashMap getDedicatedAccountUpdateInformation() {
		return this.dedicatedAccountUpdateInformation;
	}

}	
