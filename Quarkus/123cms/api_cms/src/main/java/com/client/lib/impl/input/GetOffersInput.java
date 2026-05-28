package com.client.lib.impl.input;

import java.util.HashMap;

public class GetOffersInput extends CommonAIRInput
{

	public GetOffersInput(){
		this.params = new HashMap();
	}

    /**
     * Définit la valeur de la propriété offerSelection.
     *
     * @param offerSelection
     *      allowed object is
     *      {@link Object[]}
     */
	public void setOfferSelection(Object[] offerSelection) {
		this.params.put("offerSelection", offerSelection);
	}

    /**
     * Définit la valeur de la propriété requestInactiveOffersFlag.
     *
     * @param requestInactiveOffersFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestInactiveOffersFlag(Boolean requestInactiveOffersFlag) {
		this.params.put("requestInactiveOffersFlag", requestInactiveOffersFlag);
	}

    /**
     * Définit la valeur de la propriété offerRequestedTypeFlag.
     *
     * @param offerRequestedTypeFlag
     *      allowed object is
     *      {@link String}
     */
	public void setOfferRequestedTypeFlag(String offerRequestedTypeFlag) {
		this.params.put("offerRequestedTypeFlag", offerRequestedTypeFlag);
	}

    /**
     * Définit la valeur de la propriété requestDedicatedAccountDetailsFlag.
     *
     * @param requestDedicatedAccountDetailsFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestDedicatedAccountDetailsFlag(boolean requestDedicatedAccountDetailsFlag) {
		this.params.put("requestDedicatedAccountDetailsFlag", requestDedicatedAccountDetailsFlag);
	}

    /**
     * Définit la valeur de la propriété requestSubDedicatedAccountDetailsFlag.
     *
     * @param requestSubDedicatedAccountDetailsFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestSubDedicatedAccountDetailsFlag(boolean requestSubDedicatedAccountDetailsFlag) {
		this.params.put("requestSubDedicatedAccountDetailsFlag", requestSubDedicatedAccountDetailsFlag);	
	}

    /**
     * Définit la valeur de la propriété requestFaFDetailsFlag.
     *
     * @param requestFaFDetailsFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestFaFDetailsFlag(Boolean requestFaFDetailsFlag) {
		this.params.put("requestFaFDetailsFlag", requestFaFDetailsFlag);
	}

    /**
     * Définit la valeur de la propriété requestFirstAccessibleAndExpiredBalanceAndDateFlag.
     *
     * @param requestFirstAccessibleAndExpiredBalanceAndDateFlag
     *      allowed object is
     *      {@linked Boolean}
     */
	public void setRequestFirstAccessibleAndExpiredBalanceAndDateFlag(Boolean requestFirstAccessibleAndExpiredBalanceAndDateFlag) {
		this.params.put("requestFirstAccessibleAndExpiredBalanceAndDateFlag", requestFirstAccessibleAndExpiredBalanceAndDateFlag);
	}

    /**
     * Définit la valeur de la propriété requestAttributesFlag.
     *
     * @param requestAttributesFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestAttributesFlag(Boolean requestAttributesFlag) {
		this.params.put("requestAttributesFlag", requestAttributesFlag);
	}

    /**
     * Définit la valeur de la propriété productSelection.
     *
     * @param productSelection
     *      allowed object is
     *      {@link Object[]}
     */
	public void setProductSelection(Object[] productSelection) {
		this.params.put("productSelection", productSelection);
	}

    /**
     * Définit la valeur de la propriété requestUsageCountersAndThresholdsFlag.
     *
     * @param requestUsageCountersAndThresholdsFlag
     *      allowed object is
     *      {@link Boolean}
     */
	public void setRequestUsageCountersAndThresholdsFlag(Boolean requestUsageCountersAndThresholdsFlag) {
		this.params.put("requestUsageCountersAndThresholdsFlag", requestUsageCountersAndThresholdsFlag);
	}

}
