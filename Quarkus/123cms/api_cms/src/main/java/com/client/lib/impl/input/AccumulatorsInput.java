package com.client.lib.impl.input;

import java.util.HashMap;

public class AccumulatorsInput extends CommonAIRInput
{
	public AccumulatorsInput(){
		this.params = new HashMap();
	}

	public void setAccumulatorUpdateInformatio(Object[] accumulatorUpdateInformation) {
		this.params.put("accumulatorUpdateInformation", accumulatorUpdateInformation);
	}

	public void setAccumulatorIdentifierformation(Object[] accumulatorIdentifierInformation) {
		this.params.put("accumulatorIdentifier", accumulatorIdentifierInformation);
	}
}
