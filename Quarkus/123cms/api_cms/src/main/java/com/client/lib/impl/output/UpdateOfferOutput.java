package com.client.lib.impl.output;

import java.util.Date;
import java.util.HashMap;

public class UpdateOfferOutput extends CommonAIROutput
{

	public UpdateOfferOutput(HashMap hashmap) {
		this.response = new HashMap();
		response = hashmap;
	}

	public String getOriginOperatorId() {
		return (String)this.response.get("originOperatorID");	
	}

	public Integer getOfferId() {
		return (Integer)this.response.get("offerID");
	}
	
	public Date getStartDate() {
		return (Date)this.response.get("startDate");
	}

	public Date getStartDateTime() {
		return (Date)this.response.get("startDateTime");
	}

	public Date getExpiryDate() {
		return (Date)this.response.get("expiryDate");
	}

	public Date getExpiryDateTime() {
		return (Date)this.response.get("expiryDateTime");
	}

	public Integer getOfferType() {
		 return (Integer)this.response.get("offerType");
	}

	public Integer getState() {
		return (Integer)this.response.get("state");
	}

	public Integer getPamServiceId() {
		return (Integer)this.response.get("pamServiceID");
	} 

	public String getOfferProviderId() {
		return (String)this.response.get("offerProviderID");
	}

	public Integer getProductId() {
		return (Integer)this.response.get("productID");
	}

	public Object[] getDedicatedAccountChangeInformation() {
		return (Object[])this.response.get("dedicatedAccountChangeInformation");
	}
	
}
