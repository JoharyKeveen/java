package com.client.lib.cms.models;

public class ModFinancialTransactionWrite {
    private String transactionRefnum;
    private String glAccount;
    private Long csId;
    private long documentId;
    private String useCaseCode;
    private Long payMethodId;
    private String remark;
    private double amountCashPay;

    public String getTransactionRefnum() {
        return transactionRefnum;
    }

    public void setTransactionRefnum(String transactionRefnum) {
        this.transactionRefnum = transactionRefnum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(long documentId) {
        this.documentId = documentId;
    }

    public String getUseCaseCode() {
        return useCaseCode;
    }

    public void setUseCaseCode(String useCaseCode) {
        this.useCaseCode = useCaseCode;
    }

    public Long getPayMethodId() {
        return payMethodId;
    }

    public void setPayMethodId(Long payMethodId) {
        this.payMethodId = payMethodId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public double getAmountCashPay() {
        return amountCashPay;
    }

    public void setAmountCashPay(double amountCashPay) {
        this.amountCashPay = amountCashPay;
    }

}
