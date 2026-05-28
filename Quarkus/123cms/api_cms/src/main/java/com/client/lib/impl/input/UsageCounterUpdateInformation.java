package com.client.lib.impl.input;

import java.util.HashMap;

/**
 * Created by cfa on 13/06/2017.
 */
public class UsageCounterUpdateInformation {
    protected HashMap usageCounterUpdateInformation;

    public UsageCounterUpdateInformation() {
        this.usageCounterUpdateInformation = new HashMap();
    }

    /**
     * Définit la valeur de la propriété dedicatedAccountID.
     *
     * @param usageCounterID
     *      allowed object is
     *      {@link Integer}
     */
    public void setUsageCounterID(Integer usageCounterID) {
        this.usageCounterUpdateInformation.put("usageCounterID", usageCounterID);
    }

    /**
     * Définit la valeur de la propriété dedicatedAccountValueNew.
     *
     * @param adjustmentUsageCounterMonetaryValueRelative
     *      allowed object is
     *      {@link String}
     */
    public void setAdjustmentUsageCounterMonetaryValueRelative(String adjustmentUsageCounterMonetaryValueRelative) {
        this.usageCounterUpdateInformation.put("adjustmentUsageCounterMonetaryValueRelative", adjustmentUsageCounterMonetaryValueRelative);
    }

    public Object[] getObjectArray() {
        return new Object[]{this.usageCounterUpdateInformation};
    }

}
