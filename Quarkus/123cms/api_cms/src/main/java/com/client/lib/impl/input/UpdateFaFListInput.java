package com.client.lib.impl.input;

import java.util.HashMap;

public class UpdateFaFListInput extends CommonAIRInput
{
	public UpdateFaFListInput(){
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
     * Définit la valeur de la propriété fafAction.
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
     * Définit la valeur de la propriété fafInformationList.
     *
     * @param fafInformationList
     *      allowed object is
     *      {@link Object[]}
     */
	public void setFafInformationList(Object[] fafInformationList) {
		this.params.put("fafInformationList", fafInformationList);
	}
	/**
	 * Définit la valeur de la propriété fafInformationList.
	 *
	 * @param chargingRequestInformation
	 *      allowed object is
	 *      {@link HashMap}
	 */
	public void setChargingRequestInformation(HashMap chargingRequestInformation) {
		this.params.put("chargingRequestInformation", chargingRequestInformation);
	}

}
