package com.client.lib.impl.output;

import java.util.HashMap;

public class GetOffersOutput extends CommonAIROutput
{

	public GetOffersOutput(HashMap hashmap){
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
     * Obtient la valeur de la propriété offerInformation.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	public Object[] getOfferInformation() {
		return (Object[])this.response.get("offerInformation");
	}

}
