package com.client.lib.impl.output;

import java.util.HashMap;

public class UpdateBalanceAndDateOutput extends CommonAIROutput {

	public UpdateBalanceAndDateOutput(HashMap hashmap) {
		this.response = new HashMap();
		this.response = hashmap;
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
     * Obtient la valeur de la propriété accountValue1.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getAccountValue1() {
		return (String)this.response.get("accountValue1");
	}
	
}
