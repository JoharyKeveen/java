package com.client.lib.impl.output;

import java.util.HashMap;

public class SubscriberOutput  extends CommonAIROutput {

    public SubscriberOutput(HashMap hashmap){
        this.response = new HashMap();
        this.response = hashmap;
    }
}
