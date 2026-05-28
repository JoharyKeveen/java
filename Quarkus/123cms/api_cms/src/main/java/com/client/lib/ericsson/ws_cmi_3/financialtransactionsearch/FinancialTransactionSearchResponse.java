
package com.client.lib.ericsson.ws_cmi_3.financialtransactionsearch;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour financialTransactionSearchResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="financialTransactionSearchResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="transactions" type="{http://ericsson.com/services/ws_CMI_3/financialtransactionsearch}transactionsResponse" minOccurs="0"/>
 *         &lt;element name="searchIsComplete" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "financialTransactionSearchResponse", propOrder = {

})
@XmlRootElement(name = "financialTransactionSearchResponse")
public class FinancialTransactionSearchResponse extends WsReponse {

    protected TransactionsResponse transactions;
    protected Boolean searchIsComplete;

    /**
     * Obtient la valeur de la propriété transactions.
     * 
     * @return
     *     possible object is
     *     {@link TransactionsResponse }
     *     
     */
    public TransactionsResponse getTransactions() {
        return transactions;
    }

    /**
     * Définit la valeur de la propriété transactions.
     * 
     * @param value
     *     allowed object is
     *     {@link TransactionsResponse }
     *     
     */
    public void setTransactions(TransactionsResponse value) {
        this.transactions = value;
    }

    /**
     * Obtient la valeur de la propriété searchIsComplete.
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
     * Définit la valeur de la propriété searchIsComplete.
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
