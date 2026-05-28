package com.client.lib.impl.output;


import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class GetAccountDetailsOutput extends CommonAIROutput {

	public GetAccountDetailsOutput(HashMap hashmap) {
		this.response = new HashMap();
		this.response = hashmap;
	}

	/**
	 * Obtient la valeur de la propriété serviceRemovalDate.
	 *
	 * @return
	 *          possible object is
	 *          {@link Date}
	 */
	public Date getServiceRemovalDate() {
		return (Date) this.response.get("serviceRemovalDate");
	}

	/**
	 * Obtient la valeur de la propriété serviceRemovalDate.
	 *
	 * @return
	 *          possible object is
	 *          {@link Date}
	 */
	public Date getSupervisionExpiryDate() {
		return (Date) this.response.get("supervisionExpiryDate");
	}

	/**
	 * Obtient la valeur de la propriété serviceRemovalDate.
	 *
	 * @return
	 *          possible object is
	 *          {@link Date}
	 */
	public Date getActivationDate() {
		return (Date) this.response.get("activationDate");
	}

	/**
	 * Obtient la valeur de la propriété accountGroupID.
     *
	 * @return
     *          possible object is
     *          {@link Integer}
	 */
	public Integer getAccountGroupIdType() {
		return (Integer)this.response.get("accountGroupID");
	}

    /**
     * Obtient la valeur de la propriété languageIDCurrent.
     *
     * @return
     *         possible object is
     *         {@link Integer}
     */
	public Integer getLanguageIdCurrent() {
		return (Integer)this.response.get("languageIDCurrent");
	}

	public Integer getServiceClassCurrent() {
        return (Integer)this.response.get("serviceClassCurrent");
    }

    /**
     * Obtient la valeur de la propriété offerInformationList.
     *
     * @return
     *          possible object is
     *          {@link Object[]}
     */
	//List<OfferInformation> offerInformationList = new ArrayList<OfferInformation>();
	public List<OfferInformation> getOfferInformationList() {
		List<OfferInformation> offerInformationList = new ArrayList<OfferInformation>();
		//ArrayList offerInformationListTmp = new ArrayList();
		Object[] offerInformationArrayObject = (Object[])this.response.get("offerInformationList");
		Object offerInformationObject;
		HashMap offerInformation1;
		if(offerInformationArrayObject != null && offerInformationArrayObject.length > 0){
			for (int i = 0 ; i < offerInformationArrayObject.length ; i++) {

				offerInformationObject = offerInformationArrayObject[i];
				offerInformation1 = (HashMap) offerInformationObject;

				HashMap offerInformationSaved = (HashMap)offerInformation1;
				OfferInformation offerInformation = new OfferInformation(offerInformationSaved);

				offerInformationList.add(offerInformation);
			}
		}
		return offerInformationList;
    }

	public List<Integer> getCommunityInformationCurrent() {
		List<Integer> communityIDList = new ArrayList<Integer>();
		Object[] communityIDArrayObject = (Object[])this.response.get("communityInformationCurrent");
		Object communityIDObject;
		HashMap communityID1;
		if(communityIDArrayObject != null){
            for (int i = 0 ; i < communityIDArrayObject.length ; i++) {
                communityIDObject = communityIDArrayObject[i];
                communityID1 = (HashMap) communityIDObject;
                communityIDList.add(Integer.parseInt(communityID1.get("communityID").toString()));
            }
        }
		return communityIDList;
	}

}
