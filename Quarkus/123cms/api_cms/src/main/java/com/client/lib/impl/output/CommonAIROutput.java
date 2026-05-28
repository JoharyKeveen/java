package com.client.lib.impl.output;

import java.util.Arrays;
import java.util.HashMap;

public class CommonAIROutput {

	protected HashMap response;

	public HashMap getData(){
		return this.response;
	}

	public CommonAIROutput() {
		this.response = new HashMap();
	}

    /**
     * Obtient la valeur de la propriété responseCode.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	public Integer getResponseCode() {
		return (Integer)this.response.get("responseCode");
	}

    /**
     * Obtient la valeur de la propriété originTransactionID.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getOriginTransactionId() {
		return (String)this.response.get("originTransactionID");
	}

    /**
     * Obtient la valeur de la propriété availableServerCapabilities.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
	/*public Integer getAvailableServerCapabilities() {
		return (Integer)this.response.get("availableServerCapabilities");
	}*/
	public Integer[] getAvailableServerCapabilities() {
		Object[] objectArray = (Object[]) this.response.get("availableServerCapabilities");
		return Arrays.copyOf(objectArray,objectArray.length,Integer[].class);
	}

    /**
     * Obtient la valeur de la propriété negotiatedCapablities.
     *
     * @return
     *          possible oibject is
     *          {@link int[]}
     */
	public int[] getNegotiatedCapabilities() {
		return (int[])this.response.get("negotiatedCapablities");
	}

}
