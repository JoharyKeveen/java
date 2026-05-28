package com.client.lib.impl.input;

import java.util.HashMap;

public class RefillInput extends CommonAIRInput 
{

	public RefillInput(){		
		this.params = new HashMap();
	}

	/**
	 * Définit la valeur de la propriété originOperatorId.
     *
	 * @param originOperatorId
     *      allowed object is
     *      {@link String}
	 */
	public void setOriginOperatorId(String originOperatorId) {
		this.params.put("originOperatorID", originOperatorId);
	}

    /**
     * Définit la valeur de la propriété externalData1.
     *
     * @param externalData1
     *      allowed object is
     *      {@link String}
     */
	public void setExternalData1(String externalData1) {
		this.params.put("externalData1", externalData1);
	}

    /**
     * Définit la valeur de la propriété externalData2.
     *
     * @param externalData2
     *      allowed object is
     *      {@link String}
     */
	public void setExternalData2(String externalData2) {
		this.params.put("externalData2", externalData2);
	}

    /**
     * Définit la valeur de la propriété transactionType.
     *
     * @param transactionType
     *      allowed object is
     *      {@link String}
     */
	public void setTransactionType(String transactionType) {
		this.params.put("transactionType", transactionType);
	}

    /**
     * Définit la valeur de la propriété transactionCode.
     *
     * @param transactionCode
     *      allowed object is
     *      {@link String}
     */
	public void setTransactionCode(String transactionCode) {
		this.params.put("transactionCode", transactionCode);
	}

    /**
     * Définit la valeur de la propriété messageCapability.
     *
     * @param messageCapability
     *      allowed object is
     *      {@link Object[]}
     */
	public void setMessageCapability(Object[] messageCapability) {
		this.params.put("messageCapabilityFlag", messageCapability);
	}

    /**
     * Définit la valeur de la propriété requestRefillAccountBeforeFlag.
     *
     * @param requestRefillAccountBeforeFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestRefillAccountBeforeFlag(Boolean requestRefillAccountBeforeFlag) {
		this.params.put("requestRefillAccountBeforeFlag", requestRefillAccountBeforeFlag);
	}

    /**
     * Définit la valeur de la propriété requestRefillAccountAfterFlag.
     *
     * @param requestRefillAccountAfterFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestRefillAccountAfterFlag(Boolean requestRefillAccountAfterFlag) {
		this.params.put("requestRefillAccountAfterFlag", requestRefillAccountAfterFlag);
	}

    /**
     * Définit la valeur de la propriété requestRefillDetailsFlag.
     *
     * @param requestRefillDetailsFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestRefillDetailsFlag(Boolean requestRefillDetailsFlag) {
		this.params.put("requestRefillDetailsFlag", requestRefillDetailsFlag);
	}

    /**
     * Définit la valeur de la propriété requestSubDedicatedAccountDetailsFlag.
     *
     * @param requestSubDedicatedAccountDetailsFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestSubDedicatedAccountDetailsFlag(Boolean requestSubDedicatedAccountDetailsFlag) {
		this.params.put("requestSubDedicatedAccountDetailsFlag", requestSubDedicatedAccountDetailsFlag);
	}

    /**
     * Définit la valeur de la propriété transactionAmount.
     *
     * @param transactionAmount
     *      allowed object is
     *      {@link String}
     */
	public void setTransactionAmount(String transactionAmount) {
		this.params.put("transactionAmount", transactionAmount);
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
     * Définit la valeur de la propriété refillProfileId.
     *
     * @param refillProfileId
     *      allowed object is
     *      {@link String}
     */
	public void setRefillProfileId(String refillProfileId){
		this.params.put("refillProfileID", refillProfileId);
	}

    /**
     * Définit la valeur de la propriété voucherActivationCode.
     *
     * @param voucherActivationCode
     *      allowed object is
     *      {@link String}
     */
	public void setVoucherActivationCode(String voucherActivationCode) {
		this.params.put("voucherActivationCode", voucherActivationCode);	
	}

    /**
     * Définit la valeur de la propriété selectedOption.
     *
     * @param selectedOption
     *      allowed object is
     *      {@link Integer}
     */
	public void setSelectedOption(Integer selectedOption) {
		this.params.put("selectedOption", selectedOption);
	}

    /**
     * Définit la valeur de la propriété locationNumber.
     *
     * @param locationNumber
     *      allowed object is
     *      {@link String}
     */
	public void setLocationNumber(String locationNumber) {
		this.params.put("locationNumber", locationNumber);
	}

    /**
     * Définit la valeur de la propriété locationNumberNAI.
     *
     * @param locationNumberNAI
     *      allowed object is
     *      {@link Integer}
     */
	public void setLocationNumberNAI(Integer locationNumberNAI) {
		this.params.put("locationNumberNAI", locationNumberNAI);
	}

    /**
     * Définit la valeur de la propriété refillType.
     *
     * @param refillType
     *      allowed object is
     *      {@link Integer}
     */
	public void setRefillType(Integer refillType) {
		this.params.put("refillType", refillType);
	}

    /**
     * Définit la valeur de la propriété globalCellId.
     *
     * @param globalCellId
     *      allowed object is
     *      {@link String}
     */
	public void setGloballCellId(String globalCellId) {
		this.params.put("globalCellID", globalCellId);
	}

    /**
     * Définit la valeur de la propriété validateSubscriberLocation.
     *
     * @param validateSubscriberLocation
     *      allowed object is
     *      {@link Boolean}
     */
	public void setValidateSubscriberLocation(Boolean validateSubscriberLocation) {
		this.params.put("validateSubscriberLocation", validateSubscriberLocation);
	}

    /**
     * Définit la valeur de la propriété cellIdentifier.
     *
     * @param cellIdentifier
     *      allowed object is
     *      {@link String}
     */
	public void setCellIdentifier(String cellIdentifier) {
		this.params.put("cellIdentifier", cellIdentifier);
	}

}
