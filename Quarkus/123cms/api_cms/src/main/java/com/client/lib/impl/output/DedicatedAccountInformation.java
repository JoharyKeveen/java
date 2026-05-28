package com.client.lib.impl.output;

import java.util.Date;
import java.util.HashMap;

/**
 * Created by root on 10/09/15.
 */
public class DedicatedAccountInformation {

    private HashMap dedicatedAccountInformation;

    public DedicatedAccountInformation(HashMap hashmap) {
        this.dedicatedAccountInformation = new HashMap();
        this.dedicatedAccountInformation = hashmap;
    }

    /**
     * Obtient la valeur de la propriété dedicatedAccountID.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
    public Integer getDedicatedAccountID() {
        return (Integer)this.dedicatedAccountInformation.get("dedicatedAccountID");
    }



    public void setProductId(int productID) {
        this.dedicatedAccountInformation.put("productID" ,productID);
    }

    public void setDedicatedAccountID(int dedicatedAccountID) {
        this.dedicatedAccountInformation.put("dedicatedAccountID" ,dedicatedAccountID);
    }

    public void setadjustmentAmountRelative(String adjustmentAmountRelative) {
        this.dedicatedAccountInformation.put("adjustmentAmountRelative" ,adjustmentAmountRelative);
    }

    public void setdedicatedAccountUnitType(int dedicatedAccountUnitType) {
        this.dedicatedAccountInformation.put("dedicatedAccountUnitType" ,dedicatedAccountUnitType);
    }

    /**
     * Obtient la valeur de la propriété dedicatedAccountValue1.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
    public String getDedicatedAccountValue1() {
        String dedicatedAccountValue1 = this.dedicatedAccountInformation
                                             .get("dedicatedAccountValue1")
                                             .toString();

        return dedicatedAccountValue1;
    }

    public String getDedicatedAccountActiveValue1() {
        String dedicatedAccountActiveValue1 = this.dedicatedAccountInformation
                .get("dedicatedAccountActiveValue1")
                .toString();

        return dedicatedAccountActiveValue1;
    }

    /**
     * Obtient la valeur de la propriété dedicatedAccountUnitType.
     *
     * @return
     *          possible object is
     *          {@link Integer}
     */
    public Integer getDedicatedAccountUnitType() {
        return Integer.valueOf(this.dedicatedAccountInformation.get("dedicatedAccountUnitType").toString());
    }

    /**
     * Obtient la valeur de la propriété expiryDate.
     *
     * @return
     *          possible object is
     *          {@link Date}
     */
    public Date getExpiryDate() {
        return (Date)this.dedicatedAccountInformation.get("expiryDate");
    }

    /**
     * Obtient la valeur de la propriété startDate.
     *
     * @return
     *          possible object is
     *          {@link Date}
     */
    public Date getStartDate() {
        return (Date)this.dedicatedAccountInformation.get("startDate");
    }

    public Object[] getObjectArray() {
        return new Object[]{this.dedicatedAccountInformation};
    }

    public Object getObject() {
        return this.dedicatedAccountInformation;
    }
}
