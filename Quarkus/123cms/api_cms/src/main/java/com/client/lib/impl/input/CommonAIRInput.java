package com.client.lib.impl.input;

import java.util.Date;
import java.util.HashMap;

public class CommonAIRInput {

	protected HashMap params;

	public CommonAIRInput() {
		this.params = new HashMap();
	}

	/**
	 * Définit la valeur de la propriété originNodeType.
	 *
	 * @param originNodeType
	 *      allowed object is
	 *      {@link String}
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
	 * Définit la valeur la propriété originTransactionId.
	 *
	 * @param originTransactionId
	 *      allowed object is
	 *      {@link String}
	 */
	public void setOriginTransactionId(String originTransactionId) {
		this.params.put("originTransactionID", originTransactionId);
	}

	/**
	 * Définit la valeur de la propriété requestPamInformationFlag.
	 *
	 * @param requestPamInformationFlag
	 *      allowed object is
	 *      {@link Boolean}
	 *
	 */
	public void setRequestPamInformationFlag(boolean requestPamInformationFlag) {
		this.params.put("requestPamInformationFlag", requestPamInformationFlag);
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
	 * Définit la valeur de la propriété subscriberNumber.
	 *
	 * @param subscriberNumber
	 *      allowed object is
	 *      {@link String}
	 */
	public void setSubscriberNumber(String subscriberNumber) {
		this.params.put("subscriberNumber", subscriberNumber);
	}

	/**
	 * Définit la valeur de la propriété subscriberNumber.
	 *
	 * @param subscriberNumberNAI
	 *      allowed object is
	 *      {@link String}
	 */
	public void setSubscriberNumberNAI(String subscriberNumberNAI) {
		this.params.put("subscriberNumberNAI", subscriberNumberNAI);
	}

	/**
	 * Définit la valeur de la propriété subscriberNumber.
	 *
	 * @param fafAction
	 *      allowed object is
	 *      {@link String}
	 */
	public void setFafAction(String fafAction) {
		this.params.put("fafAction", fafAction);
	}

	/**
	 * Définit la valeur de la propriété fafAction.
	 *
	 * @param fafInformation
	 *      allowed object is
	 *      {@link Object[]}
	 */
	public void setFafInformation(Object[] fafInformation) {
		this.params.put("fafInformation", fafInformation);
	}

	/**
	 * Définit la valeur de la propriété fafAction.
	 *
	 * @param chargingRequestInformation
	 *      allowed object is
	 *      {@link Object}
	 */
	public void setChargingRequestInformation(Object chargingRequestInformation) {
		this.params.put("chargingRequestInformation", chargingRequestInformation);
	}

	/**
	 * Définit la valeur de la propriété fafAction.
	 *
	 * @param fafInformation
	 *      allowed object is
	 *      {@link Object}
	 */
	public void setFafInformation(Object fafInformation) {
		this.params.put("fafInformation", fafInformation);
	}

	/**
	 * Définit la valeur de la propriété negotiatedCapabilities.
	 *
	 * @param negotiatedCapabilities
	 *      allowed object is
	 *      {@link Integer[]}
	 *
	 */
	public void setNegotiatedCapabilities(Integer[] negotiatedCapabilities) {
		this.params.put("negotiatedCapabilities", negotiatedCapabilities);
	}

	/**
	 * Définit la valeur de la propriété negotiatedCapabilities.
	 *
	 * @param languageIDNew
	 *      allowed object is
	 *      {@link Integer}
	 *
	 */
	public void setLanguageIDNew(Integer languageIDNew) {
		this.params.put("languageIDNew", languageIDNew);
	}

	/**
	 * Obtient la valeur de la propriété params.
	 *
	 * @return
	 *      possible object is
	 *      {@link HashMap}
	 */
	public HashMap getParams() {
		return this.params;
	}

}	
