package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.customerwrite.PartyRoleAssignments;

public class ModCustomerWrite {
    private Boolean csContresp;
    private String csStatus;
    private Long rsCode;
    private PartyRoleAssignments partyRoleAssignments;

    public Boolean getCsContresp() {
        return csContresp;
    }

    public void setCsContresp(Boolean csContresp) {
        this.csContresp = csContresp;
    }

    public String getCsStatus() {
        return csStatus;
    }

    public void setCsStatus(String csStatus) {
        this.csStatus = csStatus;
    }

    public Long getRsCode() {
        return rsCode;
    }

    public void setRsCode(Long rsCode) {
        this.rsCode = rsCode;
    }

    public PartyRoleAssignments getPartyRoleAssignments() {
        return partyRoleAssignments;
    }

    public void setPartyRoleAssignments(PartyRoleAssignments partyRoleAssignments) {
        this.partyRoleAssignments = partyRoleAssignments;
    }
}
