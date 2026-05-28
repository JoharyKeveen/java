package com.client.lib.impl.input;

import java.util.HashMap;

public class SubscriberInput extends CommonAIRInput  {
    public SubscriberInput(){
        this.params = new HashMap();
    }

    /**
     * Définit la valeur de la propriété selectedOption.
     *
     * @param originOperatorID
     *      allowed object is
     *      {@link String}
     */
    public void setOriginOperatorID(String originOperatorID) {
        this.params.put("originOperatorID", originOperatorID);
    }

    /**
     * Définit la valeur de la propriété selectedOption.
     *
     * @param serviceClassNew
     *      allowed object is
     *      {@link Integer}
     */
    public void setServiceClassNew(Integer serviceClassNew) {
        this.params.put("serviceClassNew", serviceClassNew);
    }

    /**
     * Définit la valeur de la propriété selectedOption.
     *
     * @param accountGroupID
     *      allowed object is
     *      {@link Integer}
     */
    public void setAccountGroupID(Integer accountGroupID) {
        this.params.put("accountGroupID", accountGroupID);
    }

    public void setBarring(boolean value) {
        this.params.put("barring", value);
    }
}
