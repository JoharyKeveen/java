package com.client.lib.impl.output;

import java.util.HashMap;

/**
 * Created by cfa on 13/06/2017.
 */
public class UpdateUsageThresholdsAndCountersOutput  extends CommonAIROutput{
    private HashMap updateUsageThresholdsAndCountersOutput;

    public UpdateUsageThresholdsAndCountersOutput(HashMap value) {

        this.updateUsageThresholdsAndCountersOutput = new HashMap();
        this.updateUsageThresholdsAndCountersOutput = value;
    }

    /*
     *   currency1
     *   currency2
     *   usageCounterUsageThresholdInformation
     *   negotiatedCapabilities
     *   availableServerCapabilities
     */
    public String getCurrency1() {

        return (String)this.updateUsageThresholdsAndCountersOutput.get("currency1");
    }

    public String getCurrency2() {

        return (String)this.updateUsageThresholdsAndCountersOutput.get("currency2");
    }
}
