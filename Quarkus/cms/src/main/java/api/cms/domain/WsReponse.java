package api.cms.domain;

import api.cms.adapters.services.clients.lib.ResponseCode;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Arrays;


public class WsReponse {

    private Integer responseCode = ResponseCode.EXCEPTION_CMS.getCode();
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String faultcode;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String faultString;

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public String getFaultcode() {
        return faultcode;
    }

    public void setFaultcode(String faultcode) {
        this.faultcode = faultcode;
    }

    public String getFaultString() {
        return faultString;
    }

    public void setFaultString(String faultString) {
        this.faultString = faultString;
    }

    public ResponseCode valueResponseCode(){
        ResponseCode rc = Arrays.stream(ResponseCode.values()).filter(r -> r.getCode() == responseCode).findFirst().orElse(ResponseCode.FAULT_SOAP);
        if(faultcode != null && faultString != null) rc.setDesc(String.format("%s:%s",faultcode,faultString));
        return rc;
    }
}
