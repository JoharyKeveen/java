package com.client.lib.cms.services;

import com.client.lib.cms.models.ModContractServiceResourcesWrite;
import com.client.lib.cms.services.utils.SoapService;
import com.client.lib.ericsson.ws_cil_5.contractserviceresourceswrite.ContractServiceresourcesWriteRequest;
import com.client.lib.ericsson.ws_cil_5.contractserviceresourceswrite.InputAttributes;
import com.client.lib.ericsson.ws_reponse.WsReponse;


public class ServiceContractServiceResourcesWrite {

    public final static WsReponse getContractSErviceResourcesWrite(ModContractServiceResourcesWrite mod, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        InputAttributes inputAttributes = new InputAttributes();
        if(mod.getSncode() != null) inputAttributes.setSncode(mod.getSncode());
        if(mod.getProfileId() != null) inputAttributes.setProfileId(mod.getProfileId());
        if(mod.getDirectoryNumbers() != null) inputAttributes.setDirectoryNumbers(mod.getDirectoryNumbers());
        return (WsReponse) call(inputAttributes, CMSUrl, cmsUser, cmsPassword);
    }

    private final static Object call( final InputAttributes inputAttributes, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        ContractServiceresourcesWriteRequest request = new ContractServiceresourcesWriteRequest();
        request.setInputAttributes(inputAttributes);
        request.setSessionChangeRequest(SoapService.getSessionChange_ws_cil_5());
        return  SoapService.Call(request,WsReponse.class,"","", CMSUrl, cmsUser, cmsPassword);
    }
}
