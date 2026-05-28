
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackagewrite;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlElementRefs;
import javax.xml.bind.annotation.XmlType;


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
 *         &lt;element name="referenceDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite}referenceDTO" minOccurs="0"/>
 *         &lt;element name="action" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="referenceDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite}referenceDTO" minOccurs="0"/>
 *         &lt;element name="contractAssignmentDTO" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackagewrite}contractAssignmentDTO" minOccurs="0"/>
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

    protected ReferenceDTO referenceDTO;
    protected SharedAccountPackage sharedAccountPackage;
    protected OwnerContract ownerContract;
    protected String action;
    protected ContractAssignmentDTO contractAssignmentDTO;

    public ReferenceDTO getReferenceDTO() {
        return referenceDTO;
    }

    public void setReferenceDTO(ReferenceDTO referenceDTO) {
        this.referenceDTO = referenceDTO;
    }

    public SharedAccountPackage getSharedAccountPackage() {
        return sharedAccountPackage;
    }

    public void setSharedAccountPackage(SharedAccountPackage sharedAccountPackage) {
        this.sharedAccountPackage = sharedAccountPackage;
    }

    public OwnerContract getOwnerContract() {
        return ownerContract;
    }

    public void setOwnerContract(OwnerContract ownerContract) {
        this.ownerContract = ownerContract;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public ContractAssignmentDTO getContractAssignmentDTO() {
        return contractAssignmentDTO;
    }

    public void setContractAssignmentDTO(ContractAssignmentDTO contractAssignmentDTO) {
        this.contractAssignmentDTO = contractAssignmentDTO;
    }
}
