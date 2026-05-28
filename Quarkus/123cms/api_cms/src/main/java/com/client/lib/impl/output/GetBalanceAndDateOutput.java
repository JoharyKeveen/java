package com.client.lib.impl.output;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class GetBalanceAndDateOutput extends CommonAIROutput
{

	public GetBalanceAndDateOutput(HashMap hashmap) {
		this.response = new HashMap();
		this.response = hashmap;
	}

    /**
     * Obtient la valeur de la propriété aggregatedBalance1.
     *
     * @return
     *          possible object is
     *          {@link String}
     */
	public String getAggregatedBalance() {
		return (String)this.response.get("aggregatedBalance1");
	}

    /**
     * Obtient la valeur de la propriété creditClearanceDate.
     *
     * @return
     *          possible object is
     *          {@link Date}
     */
	public Date getCreditClearanceDate() {
		return (Date)this.response.get("creditClearanceDate");
	}

    /**
     * Obtient la valeur de la propriété serviceRemovalDate.
     *
     * @return
     *          possible object is
     *          {@link Date}
     */
	public Date getServiceRemovalDate() {
		return (Date)this.response.get("serviceRemovalDate");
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

    /**
     * Obtient la valeur de la propriété dedicatedAccountInformation.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */

	public List<DedicatedAccountInformation> getDedicatedAccountInformation() {

		Object[] dedicatedAccountInformations = (Object[])this.response.get("dedicatedAccountInformation");
		List<DedicatedAccountInformation> dedicatedAccountInformationList = new ArrayList<DedicatedAccountInformation>();

		if (dedicatedAccountInformations != null) {
			Object dedicatedAccountInformationObject;
			HashMap hashMap;

			for (int i = 0; i < dedicatedAccountInformations.length; i++) {

				dedicatedAccountInformationObject = dedicatedAccountInformations[i];
				hashMap = (HashMap) dedicatedAccountInformationObject;
				DedicatedAccountInformation dedicatedAccountInformation = new DedicatedAccountInformation(hashMap);
				dedicatedAccountInformationList.add(dedicatedAccountInformation);

			}
		}

		return dedicatedAccountInformationList;
	}



    /**
     * Obtient la valeur de la propriété offerInformationList.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
    public Object[] getOfferInformationList() {
        return (Object[])this.response.get("offerInformationList");
    }

	public HashMap getChargingResultInformation() {
        return (HashMap)this.response.get("chargingResultInformation");
    }

}
