
package com.client.lib.ericsson.ws_cil_5.contractsharedaccountpackageread;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractSharedAccountReadInputDTO complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractSharedAccountReadInputDTO">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="contract" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread}referenceDTO" minOccurs="0"/>
 *         &lt;element name="role" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="filter" type="{http://ericsson.com/services/ws_CIL_5/contractsharedaccountpackageread}filterDTO" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractSharedAccountReadInputDTO", propOrder = {

})
public class ContractSharedAccountReadInputDTO {

    protected ReferenceDTO contract;
    @XmlElement(required = true)
    protected String role;
    protected FilterDTO filter;

    /**
     * Obtient la valeur de la propri�t� contract.
     * 
     * @return
     *     possible object is
     *     {@link ReferenceDTO }
     *     
     */
    public ReferenceDTO getContract() {
        return contract;
    }

    /**
     * D�finit la valeur de la propri�t� contract.
     * 
     * @param value
     *     allowed object is
     *     {@link ReferenceDTO }
     *     
     */
    public void setContract(ReferenceDTO value) {
        this.contract = value;
    }

    /**
     * Obtient la valeur de la propri�t� role.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRole() {
        return role;
    }

    /**
     * D�finit la valeur de la propri�t� role.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRole(String value) {
        this.role = value;
    }

    /**
     * Obtient la valeur de la propri�t� filter.
     * 
     * @return
     *     possible object is
     *     {@link FilterDTO }
     *     
     */
    public FilterDTO getFilter() {
        return filter;
    }

    /**
     * D�finit la valeur de la propri�t� filter.
     * 
     * @param value
     *     allowed object is
     *     {@link FilterDTO }
     *     
     */
    public void setFilter(FilterDTO value) {
        this.filter = value;
    }

}
