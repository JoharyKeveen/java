package com.client.lib.impl.input;

import java.util.HashMap;

public class GetFaFListInput extends CommonAIRInput
{

	public GetFaFListInput() {
		params = new HashMap();
	}

    /**
     * Définit la valeur de la propriété pRequestedOwner.
     *
     * @param pRequestedOwner
     *      allowed object is
     *      {@link Integer}
     */
	public void setRequestedOwner(Integer pRequestedOwner) {
		this.params.put("requestedOwner", pRequestedOwner);
	}

}
