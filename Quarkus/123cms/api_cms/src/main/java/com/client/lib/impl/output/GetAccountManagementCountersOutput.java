package com.client.lib.impl.output;

import java.util.HashMap;

public class GetAccountManagementCountersOutput  extends CommonAIROutput  {

    public GetAccountManagementCountersOutput(HashMap hashmap) {
        this.response = new HashMap();
        this.response = hashmap;
    }

    public Object[] getCounterInformation() {
        return (Object[])this.response.get("counterInformation");
    }
}
