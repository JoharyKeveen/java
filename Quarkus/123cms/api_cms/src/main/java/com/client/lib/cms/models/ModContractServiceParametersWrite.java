package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.contractserviceparameterswrite.ParamValuesListpartRequest;

import java.util.List;

public class ModContractServiceParametersWrite {
    private String msisdn;
    private Long coId;
    private Long snCode;
    private Long profileId;
    private List<ParamValuesListpartRequest> paramValuesListpartRequests;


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

    public Long getSnCode() {
        return snCode;
    }

    public void setSnCode(Long snCode) {
        this.snCode = snCode;
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }

    public List<ParamValuesListpartRequest> getParamValuesListpartRequests() {
        return paramValuesListpartRequests;
    }

    public void setParamValuesListpartRequests(List<ParamValuesListpartRequest> paramValuesListpartRequests) {
        this.paramValuesListpartRequests = paramValuesListpartRequests;
    }
}
