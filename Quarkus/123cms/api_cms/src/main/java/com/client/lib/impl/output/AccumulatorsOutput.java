package com.client.lib.impl.output;

import java.util.HashMap;

public class AccumulatorsOutput extends CommonAIROutput
{
	public AccumulatorsOutput(HashMap hashmap){
		this.response = new HashMap();
		this.response = hashmap;
	}
	
    /**
     * Obtient la valeur de la propriété languageIDCurrent.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getLanguageIdCurrent() {
		return (Integer)this.response.get("languageIDCurrent");
	}

    /**
     * Obtient la valeur de la propriété serviceClassCurrent.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getServiceClassCurrent() {
		return (Integer)this.response.get("serviceClassCurrent");
	}

    /**
     * Obtient la valeur de la propriété accumulatorInformation.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	public Object[] getAccumulatorInformation() {
		return (Object[])this.response.get("accumulatorInformation");
	}

    /**
     * Obtient la valeur de la propriété temporaryBlockedFlag.
     *
     * @return
     *          possible object is
     *          {@link Boolean}
     */
	public Boolean getTemporaryBlockedFlag() {
		return (Boolean)this.response.get("temporaryBlockedFlag");
	}

    /**
     * Obtient la valeur de la propriété chargingResultInformation.
     *
     * @return
     *          possible object is
     *          {@link Object{]}
     */
	public Object[] getChargingResultInformation() {
		return (Object[])this.response.get("chargingResultInformation");
	}

    /**
     * Obtient la valeur de la propriété accountFlagsAfter.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	public Object[] getAccountFlagsAfter() {
		return (Object[])this.response.get("accountFlagsAfter");
	}

    /**
     * Obtient la valeur de la propriété accountFlagsBefore.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	public Object[] getAccountFlagsBefore() {
		return (Object[])this.response.get("accountFlagsBefore");
	}

}
