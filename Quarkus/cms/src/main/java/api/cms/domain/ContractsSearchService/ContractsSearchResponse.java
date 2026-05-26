
package api.cms.domain.ContractsSearchService;

import api.cms.domain.WsReponse;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour contractsSearchResponse complex type.
 * 
 * &lt;p&gt;Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="contractsSearchResponse"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;all&amp;gt;
 *         &amp;lt;element name="contracts" type="{http://ericsson.com/services/ws_CMI_5/contractssearch}contractsResponse" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="searchIsComplete" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&amp;gt;
 *       &amp;lt;/all&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractsSearchResponse", propOrder = {

})
public class ContractsSearchResponse extends WsReponse {

    protected ContractsResponse contracts;
    protected Boolean searchIsComplete;

    /**
     * Obtient la valeur de la propri�t� contracts.
     * 
     * @return
     *     possible object is
     *     {@link ContractsResponse }
     *     
     */
    public ContractsResponse getContracts() {
        return contracts;
    }

    /**
     * D�finit la valeur de la propri�t� contracts.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractsResponse }
     *     
     */
    public void setContracts(ContractsResponse value) {
        this.contracts = value;
    }

    /**
     * Obtient la valeur de la propri�t� searchIsComplete.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isSearchIsComplete() {
        return searchIsComplete;
    }

    /**
     * D�finit la valeur de la propri�t� searchIsComplete.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSearchIsComplete(Boolean value) {
        this.searchIsComplete = value;
    }

}
