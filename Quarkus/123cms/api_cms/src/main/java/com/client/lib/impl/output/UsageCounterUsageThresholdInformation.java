package com.client.lib.impl.output;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Created by cfa on 28/03/2017.
 */
public class UsageCounterUsageThresholdInformation {
    private HashMap usageCounterUsageThresholdInformation;
    private String productID;
    private Integer usageCounterID;
    private String usageCounterMonetaryValue1;
    private String usageCounterValue;
    private List<UsageThresholdInformation> usageThresholdInformationList;


    public UsageCounterUsageThresholdInformation(HashMap hashmap) {
        this.usageCounterUsageThresholdInformation = new HashMap();
        this.usageCounterUsageThresholdInformation = hashmap;
    }

    public Integer getProductID() {
        return (Integer)this.usageCounterUsageThresholdInformation.get("productID");
    }

    public void setProductID(Integer productID) {
        this.usageCounterUsageThresholdInformation.put("productID",productID);
    }

    public Integer getUsageCounterID() {
        return (Integer)this.usageCounterUsageThresholdInformation.get("usageCounterID");
    }

    public void setUsageCounterID(Integer usageCounterID) {
        this.usageCounterUsageThresholdInformation.put("usageCounterID",usageCounterID);
    }

    public String getUsageCounterMonetaryValue1() {
        return (String)this.usageCounterUsageThresholdInformation.get("usageCounterMonetaryValue1");
    }

    public void setUsageCounterMonetaryValue1(String usageCounterMonetaryValue1) {
        this.usageCounterUsageThresholdInformation.put("usageCounterMonetaryValue1",usageCounterMonetaryValue1);
    }

    public String getUsageCounterValue() {
        return (String)this.usageCounterUsageThresholdInformation.get("usageCounterValue");
    }

    public void setUsageCounterValue(String usageCounterValue) {
        this.usageCounterUsageThresholdInformation.put("usageCounterValue",usageCounterValue);
    }

    public List<UsageThresholdInformation> getUsageThresholdInformationList() {
        Object[] usageThresholdInformations = (Object[])this.usageCounterUsageThresholdInformation.get("usageThresholdInformation");
        List<UsageThresholdInformation> usageThresholdInformationList = new ArrayList<UsageThresholdInformation>();
        if (usageThresholdInformations != null) {
            Object usageThresholdInformationObject;
            HashMap hashMap;

            for (int i = 0; i < usageThresholdInformations.length; i++) {

                usageThresholdInformationObject = usageThresholdInformations[i];
                hashMap = (HashMap) usageThresholdInformationObject;
                UsageThresholdInformation usageThresholdInformation = new UsageThresholdInformation(hashMap);
                usageThresholdInformationList.add(usageThresholdInformation);

            }

        }

        return usageThresholdInformationList;
    }
}
