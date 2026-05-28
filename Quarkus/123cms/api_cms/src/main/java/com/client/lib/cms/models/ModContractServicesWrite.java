package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.contractserviceswrite.ServicesListpartRequest;

import java.util.List;

public class ModContractServicesWrite {
    private String msisdn;
    private Long coId;
    private String coIdPub;
    private List<ServicesListpartRequest> services;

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


    public String getCoIdPub() {
        return coIdPub;
    }

    public void setCoIdPub(String coIdPub) {
        this.coIdPub = coIdPub;
    }

    public List<ServicesListpartRequest> getServices() {
        return services;
    }

    public void setServices(List<ServicesListpartRequest> services) {
        this.services = services;
    }

    @Override
    public String toString() {
        return "ModContractServicesWrite{" +
                "msisdn='" + msisdn + '\'' +
                ", coId=" + coId +
                ",coIdPub" +coIdPub+
                ", services=" + services +
                '}';
    }
}
