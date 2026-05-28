package com.client.lib.impl.output;

import java.util.HashMap;

/**
 * Created by osadmin on 10/1/15.
 */
public class ChargingResultInformation {

    private HashMap chargingResultInformation;

    public ChargingResultInformation(HashMap value) {

        this.chargingResultInformation = new HashMap();
        this.chargingResultInformation = value;

    }

    public Integer getChargingResultCode() {
        Integer chargingResultCode;
        try {
            chargingResultCode = (Integer) this.chargingResultInformation.get("chargingResultCode");
        } catch (Exception e) {
            return -1;
        }
        if (chargingResultCode == null)
            chargingResultCode = -1;
        return chargingResultCode;
    }

    public String getCost1() {
        return (String)this.chargingResultInformation.get("cost1");
    }

    public String getCurrency1() {
        return (String)this.chargingResultInformation.get("currency1");
    }

    public Integer getReservationCorrelationID() {
        return (Integer)this.chargingResultInformation.get("reservationCorrelationID");
    }

}
