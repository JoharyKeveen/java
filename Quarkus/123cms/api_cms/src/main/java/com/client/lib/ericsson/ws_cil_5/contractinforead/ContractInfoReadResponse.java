
package com.client.lib.ericsson.ws_cil_5.contractinforead;

import com.client.lib.ericsson.ws_reponse.WsReponse;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour contractInfoReadResponse complex type.
 * 
 * <p>Le fragment de sch�ma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="contractInfoReadResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="text01" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text02" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text03" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text04" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text05" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text06" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text07" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text08" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text09" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="text30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="check01" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check02" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check03" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check04" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check05" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check06" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check07" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check08" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check09" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check10" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check11" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check12" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check13" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check14" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check15" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check16" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check17" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check18" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check19" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="check20" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         &lt;element name="combo01" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo02" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo03" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo04" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo05" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo06" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo07" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo08" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo09" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="combo20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="coId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="coIdPub" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contractInfoReadResponse", namespace = "http://ericsson.com/services/ws_CIL_5/contractinforead", propOrder = {

})
@XmlRootElement(name = "contractInfoReadResponse")
public class ContractInfoReadResponse extends WsReponse {

    protected String text01;
    protected String text02;
    protected String text03;
    protected String text04;
    protected String text05;
    protected String text06;
    protected String text07;
    protected String text08;
    protected String text09;
    protected String text10;
    protected String text11;
    protected String text12;
    protected String text13;
    protected String text14;
    protected String text15;
    protected String text16;
    protected String text17;
    protected String text18;
    protected String text19;
    protected String text20;
    protected String text21;
    protected String text22;
    protected String text23;
    protected String text24;
    protected String text25;
    protected String text26;
    protected String text27;
    protected String text28;
    protected String text29;
    protected String text30;
    protected Boolean check01;
    protected Boolean check02;
    protected Boolean check03;
    protected Boolean check04;
    protected Boolean check05;
    protected Boolean check06;
    protected Boolean check07;
    protected Boolean check08;
    protected Boolean check09;
    protected Boolean check10;
    protected Boolean check11;
    protected Boolean check12;
    protected Boolean check13;
    protected Boolean check14;
    protected Boolean check15;
    protected Boolean check16;
    protected Boolean check17;
    protected Boolean check18;
    protected Boolean check19;
    protected Boolean check20;
    protected String combo01;
    protected String combo02;
    protected String combo03;
    protected String combo04;
    protected String combo05;
    protected String combo06;
    protected String combo07;
    protected String combo08;
    protected String combo09;
    protected String combo10;
    protected String combo11;
    protected String combo12;
    protected String combo13;
    protected String combo14;
    protected String combo15;
    protected String combo16;
    protected String combo17;
    protected String combo18;
    protected String combo19;
    protected String combo20;
    protected Long coId;
    protected String coIdPub;

    /**
     * Obtient la valeur de la propri�t� text01.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText01() {
        return text01;
    }

    /**
     * D�finit la valeur de la propri�t� text01.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText01(String value) {
        this.text01 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text02.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText02() {
        return text02;
    }

    /**
     * D�finit la valeur de la propri�t� text02.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText02(String value) {
        this.text02 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text03.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText03() {
        return text03;
    }

    /**
     * D�finit la valeur de la propri�t� text03.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText03(String value) {
        this.text03 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text04.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText04() {
        return text04;
    }

    /**
     * D�finit la valeur de la propri�t� text04.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText04(String value) {
        this.text04 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text05.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText05() {
        return text05;
    }

    /**
     * D�finit la valeur de la propri�t� text05.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText05(String value) {
        this.text05 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text06.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText06() {
        return text06;
    }

    /**
     * D�finit la valeur de la propri�t� text06.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText06(String value) {
        this.text06 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text07.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText07() {
        return text07;
    }

    /**
     * D�finit la valeur de la propri�t� text07.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText07(String value) {
        this.text07 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text08.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText08() {
        return text08;
    }

    /**
     * D�finit la valeur de la propri�t� text08.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText08(String value) {
        this.text08 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text09.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText09() {
        return text09;
    }

    /**
     * D�finit la valeur de la propri�t� text09.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText09(String value) {
        this.text09 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText10() {
        return text10;
    }

    /**
     * D�finit la valeur de la propri�t� text10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText10(String value) {
        this.text10 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text11.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText11() {
        return text11;
    }

    /**
     * D�finit la valeur de la propri�t� text11.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText11(String value) {
        this.text11 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text12.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText12() {
        return text12;
    }

    /**
     * D�finit la valeur de la propri�t� text12.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText12(String value) {
        this.text12 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text13.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText13() {
        return text13;
    }

    /**
     * D�finit la valeur de la propri�t� text13.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText13(String value) {
        this.text13 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text14.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText14() {
        return text14;
    }

    /**
     * D�finit la valeur de la propri�t� text14.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText14(String value) {
        this.text14 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text15.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText15() {
        return text15;
    }

    /**
     * D�finit la valeur de la propri�t� text15.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText15(String value) {
        this.text15 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text16.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText16() {
        return text16;
    }

    /**
     * D�finit la valeur de la propri�t� text16.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText16(String value) {
        this.text16 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text17.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText17() {
        return text17;
    }

    /**
     * D�finit la valeur de la propri�t� text17.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText17(String value) {
        this.text17 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text18.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText18() {
        return text18;
    }

    /**
     * D�finit la valeur de la propri�t� text18.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText18(String value) {
        this.text18 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text19.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText19() {
        return text19;
    }

    /**
     * D�finit la valeur de la propri�t� text19.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText19(String value) {
        this.text19 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text20.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText20() {
        return text20;
    }

    /**
     * D�finit la valeur de la propri�t� text20.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText20(String value) {
        this.text20 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text21.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText21() {
        return text21;
    }

    /**
     * D�finit la valeur de la propri�t� text21.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText21(String value) {
        this.text21 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text22.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText22() {
        return text22;
    }

    /**
     * D�finit la valeur de la propri�t� text22.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText22(String value) {
        this.text22 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text23.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText23() {
        return text23;
    }

    /**
     * D�finit la valeur de la propri�t� text23.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText23(String value) {
        this.text23 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text24.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText24() {
        return text24;
    }

    /**
     * D�finit la valeur de la propri�t� text24.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText24(String value) {
        this.text24 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text25.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText25() {
        return text25;
    }

    /**
     * D�finit la valeur de la propri�t� text25.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText25(String value) {
        this.text25 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text26.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText26() {
        return text26;
    }

    /**
     * D�finit la valeur de la propri�t� text26.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText26(String value) {
        this.text26 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text27.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText27() {
        return text27;
    }

    /**
     * D�finit la valeur de la propri�t� text27.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText27(String value) {
        this.text27 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text28.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText28() {
        return text28;
    }

    /**
     * D�finit la valeur de la propri�t� text28.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText28(String value) {
        this.text28 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text29.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText29() {
        return text29;
    }

    /**
     * D�finit la valeur de la propri�t� text29.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText29(String value) {
        this.text29 = value;
    }

    /**
     * Obtient la valeur de la propri�t� text30.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText30() {
        return text30;
    }

    /**
     * D�finit la valeur de la propri�t� text30.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText30(String value) {
        this.text30 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check01.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck01() {
        return check01;
    }

    /**
     * D�finit la valeur de la propri�t� check01.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck01(Boolean value) {
        this.check01 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check02.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck02() {
        return check02;
    }

    /**
     * D�finit la valeur de la propri�t� check02.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck02(Boolean value) {
        this.check02 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check03.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck03() {
        return check03;
    }

    /**
     * D�finit la valeur de la propri�t� check03.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck03(Boolean value) {
        this.check03 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check04.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck04() {
        return check04;
    }

    /**
     * D�finit la valeur de la propri�t� check04.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck04(Boolean value) {
        this.check04 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check05.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck05() {
        return check05;
    }

    /**
     * D�finit la valeur de la propri�t� check05.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck05(Boolean value) {
        this.check05 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check06.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck06() {
        return check06;
    }

    /**
     * D�finit la valeur de la propri�t� check06.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck06(Boolean value) {
        this.check06 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check07.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck07() {
        return check07;
    }

    /**
     * D�finit la valeur de la propri�t� check07.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck07(Boolean value) {
        this.check07 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check08.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck08() {
        return check08;
    }

    /**
     * D�finit la valeur de la propri�t� check08.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck08(Boolean value) {
        this.check08 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check09.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck09() {
        return check09;
    }

    /**
     * D�finit la valeur de la propri�t� check09.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck09(Boolean value) {
        this.check09 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check10.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck10() {
        return check10;
    }

    /**
     * D�finit la valeur de la propri�t� check10.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck10(Boolean value) {
        this.check10 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check11.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck11() {
        return check11;
    }

    /**
     * D�finit la valeur de la propri�t� check11.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck11(Boolean value) {
        this.check11 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check12.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck12() {
        return check12;
    }

    /**
     * D�finit la valeur de la propri�t� check12.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck12(Boolean value) {
        this.check12 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check13.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck13() {
        return check13;
    }

    /**
     * D�finit la valeur de la propri�t� check13.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck13(Boolean value) {
        this.check13 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check14.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck14() {
        return check14;
    }

    /**
     * D�finit la valeur de la propri�t� check14.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck14(Boolean value) {
        this.check14 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check15.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck15() {
        return check15;
    }

    /**
     * D�finit la valeur de la propri�t� check15.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck15(Boolean value) {
        this.check15 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check16.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck16() {
        return check16;
    }

    /**
     * D�finit la valeur de la propri�t� check16.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck16(Boolean value) {
        this.check16 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check17.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck17() {
        return check17;
    }

    /**
     * D�finit la valeur de la propri�t� check17.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck17(Boolean value) {
        this.check17 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check18.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck18() {
        return check18;
    }

    /**
     * D�finit la valeur de la propri�t� check18.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck18(Boolean value) {
        this.check18 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check19.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck19() {
        return check19;
    }

    /**
     * D�finit la valeur de la propri�t� check19.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck19(Boolean value) {
        this.check19 = value;
    }

    /**
     * Obtient la valeur de la propri�t� check20.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isCheck20() {
        return check20;
    }

    /**
     * D�finit la valeur de la propri�t� check20.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setCheck20(Boolean value) {
        this.check20 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo01.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo01() {
        return combo01;
    }

    /**
     * D�finit la valeur de la propri�t� combo01.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo01(String value) {
        this.combo01 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo02.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo02() {
        return combo02;
    }

    /**
     * D�finit la valeur de la propri�t� combo02.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo02(String value) {
        this.combo02 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo03.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo03() {
        return combo03;
    }

    /**
     * D�finit la valeur de la propri�t� combo03.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo03(String value) {
        this.combo03 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo04.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo04() {
        return combo04;
    }

    /**
     * D�finit la valeur de la propri�t� combo04.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo04(String value) {
        this.combo04 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo05.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo05() {
        return combo05;
    }

    /**
     * D�finit la valeur de la propri�t� combo05.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo05(String value) {
        this.combo05 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo06.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo06() {
        return combo06;
    }

    /**
     * D�finit la valeur de la propri�t� combo06.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo06(String value) {
        this.combo06 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo07.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo07() {
        return combo07;
    }

    /**
     * D�finit la valeur de la propri�t� combo07.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo07(String value) {
        this.combo07 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo08.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo08() {
        return combo08;
    }

    /**
     * D�finit la valeur de la propri�t� combo08.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo08(String value) {
        this.combo08 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo09.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo09() {
        return combo09;
    }

    /**
     * D�finit la valeur de la propri�t� combo09.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo09(String value) {
        this.combo09 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo10() {
        return combo10;
    }

    /**
     * D�finit la valeur de la propri�t� combo10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo10(String value) {
        this.combo10 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo11.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo11() {
        return combo11;
    }

    /**
     * D�finit la valeur de la propri�t� combo11.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo11(String value) {
        this.combo11 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo12.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo12() {
        return combo12;
    }

    /**
     * D�finit la valeur de la propri�t� combo12.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo12(String value) {
        this.combo12 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo13.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo13() {
        return combo13;
    }

    /**
     * D�finit la valeur de la propri�t� combo13.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo13(String value) {
        this.combo13 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo14.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo14() {
        return combo14;
    }

    /**
     * D�finit la valeur de la propri�t� combo14.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo14(String value) {
        this.combo14 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo15.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo15() {
        return combo15;
    }

    /**
     * D�finit la valeur de la propri�t� combo15.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo15(String value) {
        this.combo15 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo16.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo16() {
        return combo16;
    }

    /**
     * D�finit la valeur de la propri�t� combo16.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo16(String value) {
        this.combo16 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo17.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo17() {
        return combo17;
    }

    /**
     * D�finit la valeur de la propri�t� combo17.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo17(String value) {
        this.combo17 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo18.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo18() {
        return combo18;
    }

    /**
     * D�finit la valeur de la propri�t� combo18.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo18(String value) {
        this.combo18 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo19.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo19() {
        return combo19;
    }

    /**
     * D�finit la valeur de la propri�t� combo19.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo19(String value) {
        this.combo19 = value;
    }

    /**
     * Obtient la valeur de la propri�t� combo20.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombo20() {
        return combo20;
    }

    /**
     * D�finit la valeur de la propri�t� combo20.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombo20(String value) {
        this.combo20 = value;
    }

    /**
     * Obtient la valeur de la propri�t� coId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCoId() {
        return coId;
    }

    /**
     * D�finit la valeur de la propri�t� coId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCoId(Long value) {
        this.coId = value;
    }

    /**
     * Obtient la valeur de la propri�t� coIdPub.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCoIdPub() {
        return coIdPub;
    }

    /**
     * D�finit la valeur de la propri�t� coIdPub.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCoIdPub(String value) {
        this.coIdPub = value;
    }

    @Override
    public String
    toString() {
        return "ContractInfoReadResponse{" +
                "text01='" + text01 + '\'' +
                ", text02='" + text02 + '\'' +
                ", text03='" + text03 + '\'' +
                ", text04='" + text04 + '\'' +
                ", text05='" + text05 + '\'' +
                ", text06='" + text06 + '\'' +
                ", text07='" + text07 + '\'' +
                ", text08='" + text08 + '\'' +
                ", text09='" + text09 + '\'' +
                ", text10='" + text10 + '\'' +
                ", text11='" + text11 + '\'' +
                ", text12='" + text12 + '\'' +
                ", text13='" + text13 + '\'' +
                ", text14='" + text14 + '\'' +
                ", text15='" + text15 + '\'' +
                ", text16='" + text16 + '\'' +
                ", text17='" + text17 + '\'' +
                ", text18='" + text18 + '\'' +
                ", text19='" + text19 + '\'' +
                ", text20='" + text20 + '\'' +
                ", text21='" + text21 + '\'' +
                ", text22='" + text22 + '\'' +
                ", text23='" + text23 + '\'' +
                ", text24='" + text24 + '\'' +
                ", text25='" + text25 + '\'' +
                ", text26='" + text26 + '\'' +
                ", text27='" + text27 + '\'' +
                ", text28='" + text28 + '\'' +
                ", text29='" + text29 + '\'' +
                ", text30='" + text30 + '\'' +
                ", check01=" + check01 +
                ", check02=" + check02 +
                ", check03=" + check03 +
                ", check04=" + check04 +
                ", check05=" + check05 +
                ", check06=" + check06 +
                ", check07=" + check07 +
                ", check08=" + check08 +
                ", check09=" + check09 +
                ", check10=" + check10 +
                ", check11=" + check11 +
                ", check12=" + check12 +
                ", check13=" + check13 +
                ", check14=" + check14 +
                ", check15=" + check15 +
                ", check16=" + check16 +
                ", check17=" + check17 +
                ", check18=" + check18 +
                ", check19=" + check19 +
                ", check20=" + check20 +
                ", combo01='" + combo01 + '\'' +
                ", combo02='" + combo02 + '\'' +
                ", combo03='" + combo03 + '\'' +
                ", combo04='" + combo04 + '\'' +
                ", combo05='" + combo05 + '\'' +
                ", combo06='" + combo06 + '\'' +
                ", combo07='" + combo07 + '\'' +
                ", combo08='" + combo08 + '\'' +
                ", combo09='" + combo09 + '\'' +
                ", combo10='" + combo10 + '\'' +
                ", combo11='" + combo11 + '\'' +
                ", combo12='" + combo12 + '\'' +
                ", combo13='" + combo13 + '\'' +
                ", combo14='" + combo14 + '\'' +
                ", combo15='" + combo15 + '\'' +
                ", combo16='" + combo16 + '\'' +
                ", combo17='" + combo17 + '\'' +
                ", combo18='" + combo18 + '\'' +
                ", combo19='" + combo19 + '\'' +
                ", combo20='" + combo20 + '\'' +
                ", coId=" + coId +
                ", coIdPub='" + coIdPub + '\'' +
                '}';
    }
}
