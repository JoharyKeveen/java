package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.customercreate.Addresses;
import com.client.lib.ericsson.ws_cil_5.customercreate.CustomerNew;
import com.client.lib.ericsson.ws_cil_5.customercreate.CustomerWrite;
import com.client.lib.ericsson.ws_cil_5.customercreate.PaymentArrangementWrite;


public class ModCustomerCreate {
    protected CustomerNew customerNew;
    protected PaymentArrangementWrite paymentArrangementWrite;
    protected Addresses addresses;
    protected CustomerWrite customerWrite;

    public CustomerNew getCustomerNew() {
        return customerNew;
    }

    public void setCustomerNew(CustomerNew customerNew) {
        this.customerNew = customerNew;
    }

    public PaymentArrangementWrite getPaymentArrangementWrite() {
        return paymentArrangementWrite;
    }

    public void setPaymentArrangementWrite(PaymentArrangementWrite paymentArrangementWrite) {
        this.paymentArrangementWrite = paymentArrangementWrite;
    }

    public Addresses getAddresses() {
        return addresses;
    }

    public void setAddresses(Addresses addresses) {
        this.addresses = addresses;
    }

    public CustomerWrite getCustomerWrite() {
        return customerWrite;
    }

    public void setCustomerWrite(CustomerWrite customerWrite) {
        this.customerWrite = customerWrite;
    }
}
