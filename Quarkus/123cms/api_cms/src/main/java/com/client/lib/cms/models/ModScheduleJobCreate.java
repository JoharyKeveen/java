package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.scheduledjobcreate.CommandListRequest;

import java.util.Date;

/*
 *Date : 14/11/2019 14:11:2019
 *User : cfa
 */
public class ModScheduleJobCreate {
    private String msisdn;
    private String description;
    private CommandListRequest commandList;
    private Date executionDate;
    private Long coId;
    private Long csId;
    private String state;
    private String remarks;

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CommandListRequest getCommandList() {
        return commandList;
    }

    public void setCommandList(CommandListRequest commandList) {
        this.commandList = commandList;
    }

    public Date getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(Date executionDate) {
        this.executionDate = executionDate;
    }

    public Long getCoId() {
        return coId;
    }

    public void setCoId(Long coId) {
        this.coId = coId;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
