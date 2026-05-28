package com.client.lib.impl.output;

import java.util.HashMap;

/**
 * Created by cfa on 22/12/2017.
 */
public class UpdateServiceClassOutput extends CommonAIROutput {
    public UpdateServiceClassOutput(HashMap hashmap) {
        this.response = new HashMap();
        response = hashmap;
    }
}
