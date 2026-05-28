package com.client.lib.impl.input;

import java.util.HashMap;

public class GetBalanceAndDateInput extends CommonAIRInput {

	public GetBalanceAndDateInput() {
		this.params = new HashMap();
	}

    public void setMessageCapabilityFlag(HashMap messageCapabilityFlag) {
        this.params.put("messageCapabilityFlag", messageCapabilityFlag);
    }

    public void setChargingRequestInformation(ChargingRequestInformation chargingRequestInformation) {

        this.params.put("chargingRequestInformation", chargingRequestInformation.getValue());
    }

    public void setDedicatedAccountSelection(Object[] dedicatedAccountSelection) {
        this.params.put("dedicatedAccountSelection", dedicatedAccountSelection);
    }

    public void setRequestSubDedicatedAccountDetailsFlag(Boolean requestSubDedicatedAccountDetailsFlag) {
        this.params.put("requestSubDedicatedAccountDetailsFlag", requestSubDedicatedAccountDetailsFlag);
    }

    public void setRequestFirstAccessibleAndExpiredBalanceAndDateFlag(Boolean requestFirstAccessibleAndExpiredBalanceAndDateFlag) {
        this.params.put("requestFirstAccessibleAndExpiredBalanceAndDateFlag", requestFirstAccessibleAndExpiredBalanceAndDateFlag);
    }

    public void setRequestAttributesFlag(Boolean requestAttributesFlag) {
        this.params.put("requestAttributesFlag", requestAttributesFlag);
    }

}	
