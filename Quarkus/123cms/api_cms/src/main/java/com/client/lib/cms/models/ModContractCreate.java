package com.client.lib.cms.models;

import com.client.lib.ericsson.ws_cil_5.contractcreate.*;


public class ModContractCreate {
    private ContractNew contractNew;
    private ContractDeviceAdd contractDeviceAdd;
    private ContractServicesAdd contractServicesAdd;
    private ServiceResources serviceResources;
    private ServiceParameters serviceParameters;
    private ContractWrite contractWrite;


    public ContractNew getContractNew() {
        return contractNew;
    }

    public void setContractNew(ContractNew contractNew) {
        this.contractNew = contractNew;
    }

    public ContractDeviceAdd getContractDeviceAdd() {
        return contractDeviceAdd;
    }

    public void setContractDeviceAdd(ContractDeviceAdd contractDeviceAdd) {
        this.contractDeviceAdd = contractDeviceAdd;
    }

    public ContractServicesAdd getContractServicesAdd() {
        return contractServicesAdd;
    }

    public void setContractServicesAdd(ContractServicesAdd contractServicesAdd) {
        this.contractServicesAdd = contractServicesAdd;
    }

    public ServiceResources getServiceResources() {
        return serviceResources;
    }

    public void setServiceResources(ServiceResources serviceResources) {
        this.serviceResources = serviceResources;
    }

    public ServiceParameters getServiceParameters() {
        return serviceParameters;
    }

    public void setServiceParameters(ServiceParameters serviceParameters) {
        this.serviceParameters = serviceParameters;
    }

    public ContractWrite getContractWrite() {
        return contractWrite;
    }

    public void setContractWrite(ContractWrite contractWrite) {
        this.contractWrite = contractWrite;
    }
}
