package com.client.lib.impl.output;

import java.util.Date;
import java.util.HashMap;

public class GetFaFListOutput extends CommonAIROutput
{

	public GetFaFListOutput(HashMap hashmap){
		this.response = new HashMap();
		this.response = hashmap;
	}

    /**
     * Obtient la valeur de la propriété fafInformationList.
     *
     * @return
	 * 	        possible object is
     * 	        {@link Object[]}
     */
	public Object[] getFaFInformationList() {
		return (Object[])this.response.get("fafInformationList");
	}

    /**
     * Obtient la valeur de la propriété fafChangeUnbarDate.
     *
     * @return
     *          possible object is
     *          {@link Date}
     */
	public Date getFafChangeUnbarDate() {
		return (Date)this.response.get("fafChangeUnbarDate");
	}

    /**
     * Obtient la valeur de la propriété fafMaxAllowedNumbersReachedFlag.
     *
     * @return
     *          possible object is
     *          {@link Boolean}
     */
	public Boolean getFafMaxAllowedNumbersReachedflag() {
		return (Boolean)this.response.get("fafMaxAllowedNumbersReachedFlag");
	}

    /**
     * Obtient la valeur de la propriété fafChargingNotAllowedFlag.
     *
     * @return
     *          possible object is
     *          {@link Boolean}
     */
	public Boolean getFafChargingNotAllowedFlag() {
		return (Boolean)this.response.get("fafChargingNotAllowedFlag");
	}

}
