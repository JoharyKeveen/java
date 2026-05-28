package com.client.lib.impl.output;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * Created by root on 10/09/15.
 */
public class OfferInformation {

    private HashMap offerInformation;

    public OfferInformation(HashMap hashmap) {
        this.offerInformation = new HashMap();
        this.offerInformation = hashmap;
    }

    /**
     * Obtient la valeur de la propriété offerType.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
    public Integer getOfferType(){
        return (Integer)this.offerInformation.get("offerType");
    }

    /**
     * Obtient la valeur de la propriété startDateTime.
     *
     * @return
     *          posible object is
     *          {@link Date}
     */
    public Date getStartDateTime() {
        return (Date)this.offerInformation.get("startDateTime");
    }

    /**
     * Obtient la valeur de la propriété productID.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
    public Integer getProductID() {
        Integer productID = (Integer)this.offerInformation.get("productID");

        if (productID == null)
            productID = -1;

        return productID;
    }

    /**
     * Obtient la valeur de la propriété offerID.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
    public Integer getOfferID() {
        return (Integer)this.offerInformation.get("offerID");
    }

    /**
     * Obtient la valeur de la propriété offerState.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
    public Integer getOfferState() {
        return (Integer)this.offerInformation.get("offerState");
    }

    /**
     * Obtient la valeur de la propriété expiryDateTime.
     *
     * @return
     *          possible object is
     *          {@link Date}
     */
    public Date getExpiryDateTime() {
        return (Date)this.offerInformation.get("expiryDateTime");
    }

    public List<DedicatedAccountInformation>  getDedicatedAccountInformation() {

        Object[] dedicatedAccountInformations = (Object[])this.offerInformation.get("dedicatedAccountInformation");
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

}
