package api.cms.domain.ContractWrite;

public class ModContractWrite {
    private String msisdn;
    private String stmedno;
    private Long coId;
    private Long ivrLangId;
    private Long coStatus;
    private Long reason;
    private Long coDevRetention;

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

    public Long getIvrLangId() {
        return ivrLangId;
    }

    public void setIvrLangId(Long ivrLangId) {
        this.ivrLangId = ivrLangId;
    }

    public Long getCoStatus() {
        return coStatus;
    }

    public void setCoStatus(Long coStatus) {
        this.coStatus = coStatus;
    }

    public Long getReason() {
        return reason;
    }

    public void setReason(Long reason) {
        this.reason = reason;
    }

    public Long getCoDevRetention() {
        return coDevRetention;
    }

    public void setCoDevRetention(Long coDevRetention) {
        this.coDevRetention = coDevRetention;
    }

    public String getStmedno() {
        return stmedno;
    }

    public void setStmedno(String stmedno) {
        this.stmedno = stmedno;
    }
}
