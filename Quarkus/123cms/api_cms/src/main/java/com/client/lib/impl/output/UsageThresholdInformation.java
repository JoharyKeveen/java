package com.client.lib.impl.output;

import java.util.HashMap;

/**
 * Created by cfa on 28/03/2017.
 */
public class UsageThresholdInformation {
    private HashMap usageThresholdInformation;
    private Integer usageThresholdID;
    private String usageThresholdMonetaryValue1;
    private Integer usageThresholdSource;
    private String usageThresholdValue;

    public UsageThresholdInformation(HashMap hashmap) {
        this.usageThresholdInformation = new HashMap();
        this.usageThresholdInformation = hashmap;
    }

    public Integer getUsageThresholdID() {
        return (Integer)this.usageThresholdInformation.get("usageThresholdID");
    }

    public void setUsageThresholdID(Integer usageThresholdID) {
        this.usageThresholdInformation.put("usageThresholdID",usageThresholdID);
    }

    public String getUsageThresholdMonetaryValue1() {
        return (String)this.usageThresholdInformation.get("usageThresholdMonetaryValue1");
    }

    public void setUsageThresholdMonetaryValue1(String usageThresholdMonetaryValue1) {
        this.usageThresholdInformation.put("usageThresholdMonetaryValue1",usageThresholdMonetaryValue1);
    }

    public Integer getUsageThresholdSource() {
        return (Integer)this.usageThresholdInformation.get("usageThresholdSource");
    }

    public void setUsageThresholdSource(Integer usageThresholdSource) {
        this.usageThresholdInformation.put("usageThresholdSource",usageThresholdSource);
    }

    public String getUsageThresholdValue() {
        return (String)this.usageThresholdInformation.get("usageThresholdValue");
    }

    public void setUsageThresholdValue(String usageThresholdValue) {
        this.usageThresholdInformation.put("usageThresholdValue",usageThresholdValue);
    }
}
