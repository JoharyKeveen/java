
package com.client.lib.ericsson.ws_cmi_5.balancehistoryread;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for balanceHistoryReadResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="balanceHistoryReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="balances" type="{http://ericsson.com/services/ws_CMI_5/balancehistoryread}balancesResponse" minOccurs="0"/>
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
@XmlType(name = "balanceHistoryReadResponse", propOrder = {

})
@XmlRootElement(name = "balanceHistoryReadResponse")
public class BalanceHistoryReadResponse extends WsReponse {

    protected BalancesResponse balances;
    protected Boolean searchIsComplete;

    /**
     * Gets the value of the balances property.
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
     * Sets the value of the balances property.
     * 
     * @param value
     *     allowed object is
     *     {@link BalancesResponse }
     *     
     */
    public void setBalances(BalancesResponse value) {
        this.balances = value;
    }

    /**
     * Gets the value of the searchIsComplete property.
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
     * Sets the value of the searchIsComplete property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setSearchIsComplete(Boolean value) {
        this.searchIsComplete = value;
    }

    @Override
    public String toString() {
        return "BalanceHistoryReadResponse{" +
                "balances=" + balances +
                ", searchIsComplete=" + searchIsComplete +
                '}';
    }
}
