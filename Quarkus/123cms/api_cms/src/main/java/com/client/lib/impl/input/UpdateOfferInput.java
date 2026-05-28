package com.client.lib.impl.input;

import java.util.Date;
import java.util.HashMap;

public class UpdateOfferInput extends CommonAIRInput
{

	public UpdateOfferInput(){
		this.params = new HashMap();
	}

	/**
	 * Définit la valeur de la propriété offerId.
     *
	 * @param offerId
     *      allowed object is
     *      {@link Integer}
	 */
	public void setOfferId(Integer offerId) {
		this.params.put("offerID", offerId);
	}

    /**
     * Définit la valeur de la propriété startDate.
     *
     * @param startDate
     *      allowed object is
     *      {@link Date}
     */
	public void setStartDate(Date startDate) {
		this.params.put("startDate", startDate);
	}

    /**
     * Définit la valeur de la propriété startDateTime.
     *
     * @param startDateTime
     *      allowed object is
     *      {@link }
     */
	public void setStartDateTime(Date startDateTime) {
		this.params.put("startDateTime", startDateTime);
	}

    /**
     * Définit la valeur de la propriété startDateRelative.
     *
     * @param startDateRelative
     *      allowed object is
     *      {@link Integer}
     */
	public void setStartDateRelative(Integer startDateRelative) {
		this.params.put("startDateRelative", startDateRelative);		
	}

    /**
     * Définit la valeur de la propriété startDateTimeRelative.
     *
     * @param startDateTimeRelative
     *      allowed object is
     *      {@link Integer}
     */
	public void setStartDateTimeRelative(Integer startDateTimeRelative) {
		this.params.put("startDateTimeRelative", startDateTimeRelative);         
	}

    /**
     * Définit la valeur de la propriété expiryDate.
     *
     * @param expiryDate
     *      allowed object is
     *      {@link Date}
     */
	public void setExpiryDate(Date expiryDate) {
		this.params.put("expiryDate", expiryDate);
	}

    /**
     * Définit la valeur de la propriété expiryDateTime.
     *
     * @param expiryDateTime
     *      allowed object is
     *      {@link Date}
     */
	public void setExpiryDateTime(Date expiryDateTime) {
		this.params.put("expiryDateTime", expiryDateTime);
	}

    /**
     * Définit la valeur de la propriété offerType.
     *
     * @param offerType
     *      allowed object is
     *      {@link Integer}
     */
	public void setOfferType(Integer offerType) {
		this.params.put("offerType", offerType);
	}

    /**
     * Définit la valeur de la propriété .
     *
     * @param pamServiceId
     *      allowed object is
     *      {@link Integer}
     */
	public void setPamServiceId(Integer pamServiceId) {
		this.params.put("pamServiceID", pamServiceId);
	}

    /**
     * Définit la valeur de la propriété startPamPeriodIndicator.
     *
     * @param startPamPeriodIndicator
     *      allowed object is
     *      {@link Integer}
     */
	public void setStartPamPeriodIndicator(Integer startPamPeriodIndicator) {
		this.params.put("startPamPeriodIndicator", startPamPeriodIndicator);
	}

    /**
     * Définit la valeur de la propriété expiryPamIndicator.
     *
     * @param expiryPamIndicator
     *      allowed object is
     *      {@link Integer}
     */
	public void setExpiryPamPeriodIndicator(Integer expiryPamIndicator) {
		this.params.put("expiryPamIndicator", expiryPamIndicator);	
	}

    /**
     * Définit la valeur de la propriété offerProviderId.
     *
     * @param offerProviderId
     *      allowed object is
     *      {@link String}
     */
	public void setOfferProviderId(String offerProviderId) {
		this.params.put("offerProviderID", offerProviderId);
	}

    /**
     * Définit la valeur de la propriété attributeUpdateInformationList.
     *
     * @param attributeUpdateInformationList
     *      allowed object is
     *      {@link Object[]}
     */
	public void setAttributeUpdateInformationList(Object[] attributeUpdateInformationList) {
		this.params.put("attributeUpdateInformationList", attributeUpdateInformationList);	
	}

    /**
     * Définit la valeur de la propriété currentTimeOffset.
     *
     * @param currentTimeOffset
     *      allowed object is
     *      {@link Boolean}
     */
	public void setCurrentTimeOffset(Boolean currentTimeOffset) {
		this.params.put("currentTimeOffset", currentTimeOffset);
	}

    /**
     * Définit la valeur de la propriété dedicatedAccountUpdateInformation.
     *
     * @param dedicatedAccountUpdateInformation
     *      allowed object is
     *      {@link Object[]}
     */
	public void setDedicatedAccountUpdateInformation(Object[] dedicatedAccountUpdateInformation) {
		this.params.put("dedicatedAccountUpdateInformation", dedicatedAccountUpdateInformation);
	}

    /**
     * Définit la valeur de la propriété productId.
     *
     * @param productId
     *      allowed object is
     *      {@link Integer}
     */
	public void setProductId(Integer productId) {
		this.params.put("productID", productId);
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

}
