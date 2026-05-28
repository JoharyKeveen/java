package com.client.lib.impl.output;

import java.util.HashMap;

/**
 * Created by osadmin on 11/23/15.
 */
public class AddPeriodicAccountManagementDataOutput extends CommonAIROutput {
    public AddPeriodicAccountManagementDataOutput (HashMap hashmap){
        this.response = new HashMap();
        this.response = hashmap;
    }

}
