package com.client.lib.impl.output;

import java.util.Date;
import java.util.HashMap;

public class Voucher extends CommonAIROutput {

    public Voucher(HashMap hashmap){
        this.response = new HashMap();
        this.response = hashmap;
    }

    public Date getExpiryDate() {
        return (Date) this.response.get("expiryDate");
    }

    public String getVoucherGroup() {
        return (String) this.response.get("voucherGroup");
    }

    public String getCurrency() {
        return (String) this.response.get("currency");
    }

    public Integer getState() {
        return (Integer) this.response.get("state");
    }

    public String getBatchId() {
        return (String) this.response.get("batchId");
    }

    public String getValue() {
        return (String) this.response.get("value");
    }
}
