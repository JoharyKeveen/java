package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.contractserviceresourceswrite.DirectoryNumber;

public class ModContractServiceResourcesWrite {

    private Long sncode;
    private Long profileId;
    private DirectoryNumber directoryNumbers;


    public Long getSncode() {
        return sncode;
    }

    public void setSncode(Long sncode) {
        this.sncode = sncode;
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }

    public DirectoryNumber getDirectoryNumbers() {
        return directoryNumbers;
    }

    public void setDirectoryNumbers(DirectoryNumber directoryNumbers) {
        this.directoryNumbers = directoryNumbers;
    }
}
