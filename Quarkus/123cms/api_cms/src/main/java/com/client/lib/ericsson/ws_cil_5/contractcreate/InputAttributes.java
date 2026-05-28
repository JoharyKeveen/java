
package com.client.lib.ericsson.ws_cil_5.contractcreate;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import java.util.List;


/**
 * <p>Classe Java pour inputAttributes complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="inputAttributes">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contractNew" type="{http://www.w3.org/2001/XMLSchema}contractnew" minOccurs="0"/>
 *         &lt;element name="contractDeviceAdd" type="{http://www.w3.org/2001/XMLSchema}contractDeviceAdd" minOccurs="0"/>
 *         &lt;element name="contractServicesAdd" type="{http://www.w3.org/2001/XMLSchema}contractServicesAdd" minOccurs="0"/>
 *         &lt;element name="serviceResources" type="{http://www.w3.org/2001/XMLSchema}ServiceResources" minOccurs="0"/>
 *         &lt;element name="serviceParameters" type="{http://www.w3.org/2001/XMLSchema}serviceParameters" minOccurs="0"/>
 *         &lt;element name="contractWrite" type="{http://www.w3.org/2001/XMLSchema}contractWrite" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inputAttributes", propOrder = {

})
public class InputAttributes {
    protected ContractNew contractNew;
    protected ContractDeviceAdd contractDeviceAdd;
    protected ContractServicesAdd contractServicesAdd;
    protected ServiceResources serviceResources;
    protected ServiceParameters serviceParameters;
    protected ContractWrite contractWrite;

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

    public void setServiceResources(ServiceResources serviceResources) {
        this.serviceResources = serviceResources;
    }

    public ServiceParameters getServiceParameters() {
        return serviceParameters;
    }

    public ServiceResources getServiceResources() {
        return serviceResources;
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

    @Override
    public String toString() {
        return "InputAttributes{" +
                "contractNew=" + contractNew +
                ", contractDeviceAdd=" + contractDeviceAdd +
                ", contractServicesAdd=" + contractServicesAdd +
                ", servicesResources=" + serviceResources +
                ", serviceParameters=" + serviceParameters +
                ", contractWrite=" + contractWrite +
                '}';
    }
}
