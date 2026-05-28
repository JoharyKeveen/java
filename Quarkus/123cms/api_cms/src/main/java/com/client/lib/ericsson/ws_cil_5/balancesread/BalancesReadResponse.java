//
// Ce fichier a �t� g�n�r� par l'impl�mentation de r�f�rence JavaTM Architecture for XML Binding (JAXB), v2.2.5-2 
// Voir <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Toute modification apport�e � ce fichier sera perdue lors de la recompilation du sch�ma source. 
// G�n�r� le : 2015.09.07 � 12:30:45 PM EAT 
//


package com.client.lib.ericsson.ws_cil_5.balancesread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour balancesReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="balancesReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="balances" type="{http://ericsson.com/services/ws_CIL_5/balancesread}balancesResponse" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "balancesReadResponse", propOrder = {

})
@XmlRootElement(name = "balancesReadResponse")
public class BalancesReadResponse extends WsReponse {

    protected BalancesResponse balances;

    /**
     * Obtient la valeur de la propri�t� balances.
     * 
     * @return
     *     possible object is
     *     {@link BalancesResponse }
     *     
     */
    public BalancesResponse getBalances() {
        return balances;
    }

    /**
     * D�finit la valeur de la propri�t� balances.
     * 
     * @param value
     *     allowed object is
     *     {@link BalancesResponse }
     *     
     */
    public void setBalances(BalancesResponse value) {
        this.balances = value;
    }

    @Override
    public String toString() {
        return "BalancesReadResponse{" +
                "balances=" + balances +
                '}';
    }
}
