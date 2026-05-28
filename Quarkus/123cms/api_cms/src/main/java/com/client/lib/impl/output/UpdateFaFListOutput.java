package com.client.lib.impl.output;

import java.util.Date;
import java.util.HashMap;

public class UpdateFaFListOutput extends CommonAIROutput
{
	public UpdateFaFListOutput(HashMap hashmap){
		this.response = new HashMap();
		this.response = hashmap;
	}

	public String getOriginOperatorId() {
		return (String)this.response.get("originOperatorID");
	}

	public int[] getAllowedOptions() {
		return (int[])this.response.get("allowedOptions");
	}

	public Boolean getFafMaxAllowedNumbersReachedFlag() {
		return (Boolean)this.response.get("fafMaxAllowedNumbersReachedFlag");
	}

	public Date getFafChangeUnbarDate() {
		return (Date)this.response.get("fafChangeUnbarDate");	
	}

	public Integer getNotAllowedReason() {
		return (Integer)this.response.get("notAllowedReason");
	}

	public Object[] getChargingResultInformation() {
		return (Object[])this.response.get("chargingResultInformation");
	}

}
