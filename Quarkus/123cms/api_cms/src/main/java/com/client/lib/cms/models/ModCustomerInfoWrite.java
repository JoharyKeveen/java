package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.customerinfowrite.InputAttributes;

public class ModCustomerInfoWrite {
    private String msisdn;
    private InputAttributes inputAttributes;

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public InputAttributes getInputAttributes() {
        return inputAttributes;
    }

    public void setInputAttributes(InputAttributes inputAttributes) {
        this.inputAttributes = inputAttributes;
    }
}
