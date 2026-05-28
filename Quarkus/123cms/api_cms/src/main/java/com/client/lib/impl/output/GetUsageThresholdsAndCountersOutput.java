package com.client.lib.impl.output;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Created by osadmin on 10/11/15.
 */
public class GetUsageThresholdsAndCountersOutput extends CommonAIROutput {

    private HashMap getUsageThresholdsAndCountersOutput;

    public GetUsageThresholdsAndCountersOutput(HashMap value) {
        this.response = value;
        this.getUsageThresholdsAndCountersOutput = new HashMap();
        this.getUsageThresholdsAndCountersOutput = value;
    }

    /*
         *   currency1
         *   currency2
         *   usageCounterUsageThresholdInformation
         *   negotiatedCapabilities
         *   availableServerCapabilities
         */
    public String getCurrency1() {
        return (String)this.getUsageThresholdsAndCountersOutput.get("currency1");
    }

    public String getCurrency2() {
        return (String)this.getUsageThresholdsAndCountersOutput.get("currency2");
    }

    public List<UsageCounterUsageThresholdInformation> getUsageCounterUsageThresholdInformation() {

        Object[] usageCounterUsageThresholdInformations = (Object[])this.getUsageThresholdsAndCountersOutput.get("usageCounterUsageThresholdInformation");
        List<UsageCounterUsageThresholdInformation> usageCounterUsageThresholdInformationList = new ArrayList<UsageCounterUsageThresholdInformation>();

        if (usageCounterUsageThresholdInformations != null) {
            Object usageCounterUsageThresholdInformationObject;
            HashMap hashMap;

            for (int i = 0; i < usageCounterUsageThresholdInformations.length; i++) {

                usageCounterUsageThresholdInformationObject = usageCounterUsageThresholdInformations[i];
                hashMap = (HashMap) usageCounterUsageThresholdInformationObject;
                UsageCounterUsageThresholdInformation usageCounterUsageThresholdInformation = new UsageCounterUsageThresholdInformation(hashMap);
                usageCounterUsageThresholdInformationList.add(usageCounterUsageThresholdInformation);

            }
        }

        return usageCounterUsageThresholdInformationList;
    }

}
