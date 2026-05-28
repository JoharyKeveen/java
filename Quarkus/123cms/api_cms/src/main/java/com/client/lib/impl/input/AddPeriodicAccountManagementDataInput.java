package com.client.lib.impl.input;

import java.util.HashMap;

/**
 * Created by osadmin on 11/23/15.
 */
public class AddPeriodicAccountManagementDataInput extends CommonAIRInput  {

    public AddPeriodicAccountManagementDataInput() {
        this.params = new HashMap();
    }

    public void setPamInformationList(Object[] pamInformationList) {
        this.params.put("pamInformationList",pamInformationList);
    }

}
