
package com.client.lib.ericsson.ws_cil_4.financialdocumentsearch;


import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour financialDocumentSearchResponse complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="financialDocumentSearchResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="documents" type="{http://ericsson.com/services/ws_CIL_4/financialdocumentsearch}documentsResponse" minOccurs="0"/>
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
@XmlType(name = "financialDocumentSearchResponse", propOrder = {

})
@XmlRootElement(name = "financialDocumentSearchResponse")
public class FinancialDocumentSearchResponse extends WsReponse {

    protected DocumentsResponse documents;
    protected Boolean searchIsComplete;

    /**
     * Obtient la valeur de la propriété documents.
     * 
     * @return
     *     possible object is
     *     {@link DocumentsResponse }
     *     
     */
    public DocumentsResponse getDocuments() {
        return documents;
    }

    /**
     * Définit la valeur de la propriété documents.
     * 
     * @param value
     *     allowed object is
     *     {@link DocumentsResponse }
     *     
     */
    public void setDocuments(DocumentsResponse value) {
        this.documents = value;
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
