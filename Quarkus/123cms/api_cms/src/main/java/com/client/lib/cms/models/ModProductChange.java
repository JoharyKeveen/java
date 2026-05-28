package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.productchange.SequenceOfServicesAndServicePackagesRequest;

public class ModProductChange {

    private String msisdn;
    private Long coId;
    private Long newRpcode;
    private SequenceOfServicesAndServicePackagesRequest sequenceOfServicesAndServicePackages;

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public Long getCoId() {
        return coId;
    }

    public void setCoId(Long coId) {
        this.coId = coId;
    }

    public Long getNewRpcode() {
        return newRpcode;
    }

    public void setNewRpcode(Long newRpcode) {
        this.newRpcode = newRpcode;
    }

    public SequenceOfServicesAndServicePackagesRequest getSequenceOfServicesAndServicePackages() {
        return sequenceOfServicesAndServicePackages;
    }

    public void setSequenceOfServicesAndServicePackages(SequenceOfServicesAndServicePackagesRequest sequenceOfServicesAndServicePackages) {
        this.sequenceOfServicesAndServicePackages = sequenceOfServicesAndServicePackages;
    }
}
