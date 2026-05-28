package com.client.lib.impl.input;

import java.util.HashMap;

/**
 * Created by cfa on 22/12/2017.
 */
public class UpdateServiceClassInput extends CommonAIRInput {

    public UpdateServiceClassInput(){
        this.params = new HashMap();
    }

    public void setServiceClassNew(int serviceClassNew) {
        this.params.put("serviceClassNew", serviceClassNew);
    }

    public void setServiceClassAction(String serviceClassAction) {
        this.params.put("serviceClassAction", serviceClassAction);
    }

    public void setServiceClassCurrent(int serviceClassCurrent) {
        this.params.put("serviceClassCurrent", serviceClassCurrent);
    }
}
