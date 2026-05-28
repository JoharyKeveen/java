package com.client.lib.ericsson.ws_cil_5.contractcreate;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractServiceResourcesWrite complex type.
 *
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 *
 * <pre>
 * &lt;complexType name="contractServiceResourcesWrite">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="sncode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="profileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="directoryNumbers" type="{http://www.w3.org/2001/XMLSchema}directoryNumber" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractServiceResourcesWrite", propOrder = {

})
@XmlRootElement(name = "contractServiceResourcesWrite")
public class ContractServiceResourcesWrite {
    protected Long sncode;
    protected Long profileId;
    protected DirectoryNumber directoryNumbers;


    public Long getSncode() {
        return sncode;
    }

    public void setSncode(Long sncode) {
        this.sncode = sncode;
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }


    public DirectoryNumber getDirectoryNumbers() {
        return directoryNumbers;
    }

    public void setDirectoryNumbers(DirectoryNumber directoryNumbers) {
        this.directoryNumbers = directoryNumbers;
    }
}
