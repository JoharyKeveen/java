package com.client.lib.impl.input;

import java.util.HashMap;

/**
 * Created by osadmin on 11/23/15.
 */
public class PamInformationOld {
    private HashMap pamInformation;
    public PamInformationOld(){
        pamInformation = new HashMap();
    }
    public void setPamClassID(Integer pamClassID){
        this.pamInformation.put("pamClassID",pamClassID);
    }
    public void setPamServiceID(Integer pamServiceID){
        this.pamInformation.put("pamServiceID",pamServiceID);
    }
    public void setScheduleID(Integer scheduleID){
        this.pamInformation.put("scheduleID",scheduleID);
    }
    public HashMap getValue() {
        return this.pamInformation;
    }

}
