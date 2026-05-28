package com.client.lib.impl.output;

import java.util.HashMap;

public class RefillOutput extends CommonAIROutput
{

	public RefillOutput(HashMap hashmap){
		response = new HashMap();
		response = hashmap;
	}

    /**
     * Obtient la valeur de la propriété originOperatorID.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getOriginOperatorId() {
		return (String)this.response.get("originOperatorID");
	}

    /**
     * Obtient la valeur de la propriété masterAccountNumber.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getMasterAccountNumber() {
		return (String)this.response.get("masterAccountNumber");
	}

    /**
     * Obtient la valeur de la propriété languageIDCurrent.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getLanguageIDCurrent() {
		return (Integer)this.response.get("languageIDCurrent");
	}

    /**
     * Obtient la valeur de la propriété promotionAnnouncementCode.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getPromotionAnnouncementCode() {
		return (Integer)this.response.get("promotionAnnouncementCode");
	}

    /**
     * Obtient la valeur de la propriété voucherAgent.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getVoucherAgent() {
		return (String)this.response.get("voucherAgent");
	}

    /**
     * Obtient la valeur de la propriété voucherSerialNumber.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getVoucherSerialNumber() {
		return (String)this.response.get("voucherSerialNumber");
	}

    /**
     * Obtient la valeur de la propriété voucherGroup.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getVoucherGroup() {
		return (String)this.response.get("voucherGroup");
	}

    /**
     * Obtient la valeur de la propriété transactionCurrency.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getTransactionCurrency() {
		return (String)this.response.get("transactionCurrency");
	}

    /**
     * Obtient la valeur de la propriété transactionAmount.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getTransactionAmount() {
		return (String)this.response.get("transactionAmount");
	}

    /**
     * Obtient la valeur de la propriété transactionAmountConverted.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getTransactionAmountConverted() {
		return (String)this.response.get("transactionAmountConverted");
	}

    /**
     * Obtient la valeur de la propriété currency1.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getCurrency1() {
		return (String)this.response.get("currency1");
	}

    /**
     * Obtient la valeur de la propriété currency2.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getCurrency2() {
		return (String)this.response.get("currency2");
	}

    /**
     * Obtient la valeur de la propriété refillInformation");.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	public Object[] getRefillInformation() {
		return (Object[])this.response.get("refillInformation");
	}

    /**
     * Obtient la valeur de la propriété accountBeforeRefill.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	public Object[] getAccountBeforeRefill() {
		return (Object[])this.response.get("accountBeforeRefill");
	}

    /**
     * Obtient la valeur de la propriété accountAfterRefill.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	public Object[] getAccountAfterRefill() {
		return (Object[])this.response.get("accountAfterRefill");
	}

    /**
     * Obtient la valeur de la propriété refillFraudCount.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getRefillFraudCount() {
		return (Integer)this.response.get("refillFraudCount");
	}

    /**
     * Obtient la valeur de la propriété selectedOption.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getSelectedOption() {
		return (Integer)this.response.get("selectedOption");
	}

    /**
     * Obtient la valeur de la propriété refillType.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getRefillType() {
		return (Integer)this.response.get("refillType");
	}

    /**
     * Obtient la valeur de la propriété segmentationID.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getSegmentationId() {
		return (String)this.response.get("segmentationID");
	}

}
