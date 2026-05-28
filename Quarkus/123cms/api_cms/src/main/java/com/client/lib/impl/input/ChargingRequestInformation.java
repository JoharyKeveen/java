package com.client.lib.impl.input;

import java.util.HashMap;

/**
 * Created by root on 25/09/15.
 */
public class ChargingRequestInformation {

    private HashMap chargingRequestInformation;

    public ChargingRequestInformation() {
        this.chargingRequestInformation = new HashMap();
    }

    /**
     * Définit la valeur de la propriété .
     *
     * @param chargingType
     *      allowed object is
     *      {@link Integer}
     */
    public void setChargingType(Integer chargingType) {
        this.chargingRequestInformation.put("chargingType", chargingType);
    }

    /**
     * Définit la valeur de la propriété .
     *
     * @param chargingIndicator
     *      allowed object is
     *      {@link Integer}
     */
    public void setChargingIndicator(Integer chargingIndicator) {
        this.chargingRequestInformation.put("chargingIndicator", chargingIndicator);
    }

    /**
     * Définit la valeur de la propriété .
     *
     * @param reservationCorrelationID
     *      allowed object is
     *      {@link Integer}
     */
    public void setReservationCorrelationID(Integer reservationCorrelationID) {
        this.chargingRequestInformation.put("reservationCorrelationID", reservationCorrelationID);
    }

    public HashMap getValue() {
        return this.chargingRequestInformation;
    }
}
