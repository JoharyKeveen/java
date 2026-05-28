package com.client.lib.impl.input;

import java.util.HashMap;

public class UpdateVoucherStateInput  extends CommonAIRInput {

    public UpdateVoucherStateInput(){
        this.params = new HashMap();
    }

    /**
     * Définit la valeur de la propriété selectedOption.
     *
     * @param newState
     *      allowed object is
     *      {@link Integer}
     */
    public void setNewState(Integer newState) {
        this.params.put("newState", newState);
    }

    /**
     * Définit la valeur de la propriété selectedOption.
     *
     * @param oldState
     *      allowed object is
     *      {@link Integer}
     */
    public void setOldState(Integer oldState) {
        this.params.put("oldState", oldState);
    }


}
