package com.client.lib.impl.input;

import java.util.HashMap;

public class DedicatedAccountUpdateInformation {

	protected HashMap dedicatedAccountUpdateInformation;

	public DedicatedAccountUpdateInformation() {
		this.dedicatedAccountUpdateInformation = new HashMap();
	}

    /**
     * Définit la valeur de la propriété dedicatedAccountID.
     *
     * @param dedicatedAccountID
     *      allowed object is
     *      {@link Integer}
     */
	public void setDedicatedAccountID(Integer dedicatedAccountID) {
		this.dedicatedAccountUpdateInformation.put("dedicatedAccountID", dedicatedAccountID);
	}

    /**
     * Définit la valeur de la propriété dedicatedAccountValueNew.
     *
     * @param adjustmentAmountRelative
     *      allowed object is
     *      {@link String}
     */
    public void setAdjustmentAmountRelative(String adjustmentAmountRelative) {
        this.dedicatedAccountUpdateInformation.put("adjustmentAmountRelative", adjustmentAmountRelative);
    }

    /**
     * Définit la valeur de la propriété dedicatedAccountValueNew.
     *
     * @param dedicatedAccountValueNew
     *      allowed object is
     *      {@link String}
     */
    public void setDedicatedAccountValueNew(String dedicatedAccountValueNew) {
        this.dedicatedAccountUpdateInformation.put("dedicatedAccountValueNew", dedicatedAccountValueNew);
    }

    /**
     * Définit la valeur de la propriété dedicatedAccountUnitType.
     *
     * @param dedicatedAccountUnitType
     *      allowed object is
     *      {@link int}
     */
    public void setDedicatedAccountUnitType(Integer dedicatedAccountUnitType) {
        this.dedicatedAccountUpdateInformation.put("dedicatedAccountUnitType", dedicatedAccountUnitType);
    }

    /**
     * Obtient la valeur de la propriété dedicatedAccountUpdateInformation.
     *
     * @return
     *      possible object is
     *      {@link Object[]}
     */
    public Object[] getObjectArray() {
        return new Object[]{this.dedicatedAccountUpdateInformation};
    }

}	
