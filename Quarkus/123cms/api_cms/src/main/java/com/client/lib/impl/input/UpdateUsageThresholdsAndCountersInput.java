package com.client.lib.impl.input;

import java.util.HashMap;

/**
 * Created by cfa on 13/06/2017.
 */
public class UpdateUsageThresholdsAndCountersInput extends CommonAIRInput {
    public UpdateUsageThresholdsAndCountersInput() {
        this.params = new HashMap();
    }

    /**
     * Définit la valeur de la propriété dedicatedAccountUpdateInformation.
     *
     * @param usageCounterUpdateInformation
     *      allowed object is
     *      {@link Object[]}
     */
    public void setUsageCounterUpdateInformation(Object[] usageCounterUpdateInformation) {
        this.params.put("usageCounterUpdateInformation", usageCounterUpdateInformation);
    }

    /**
     * Définit la valeur de la propriété transactionCurrency.
     *
     * @param transactionCurrency
     *      allowed object is
     *      {@link String}
     */
    public void setTransactionCurrency(String transactionCurrency) {
        this.params.put("transactionCurrency", transactionCurrency);
    }
}
