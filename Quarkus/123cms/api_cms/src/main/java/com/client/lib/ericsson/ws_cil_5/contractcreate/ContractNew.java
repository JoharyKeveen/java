package com.client.lib.ericsson.ws_cil_5.contractcreate;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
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
     *         &lt;element name="csId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="contractTypeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="sccode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="submId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="plcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="chargingPeriodAdjustmentReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="rpcode" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="sdpId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *       &lt;/all>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "contractnew", propOrder = {

    })
    public class ContractNew {
        protected Long csId;
        protected Long contractTypeId;
        protected Long sccode;
        protected Long submId;
        protected Long plcode;
        protected String chargingPeriodAdjustmentReference;
        protected Long rpcode;
        protected Long sdpId;



        public void setCsId(Long csId) {
            this.csId = csId;
        }

        public void setContractTypeId(Long contractTypeId) {
            this.contractTypeId = contractTypeId;
        }

        public void setSccode(Long sccode) {
            this.sccode = sccode;
        }

        public void setSubmId(Long submId) {
            this.submId = submId;
        }

        public void setPlcode(Long plcode) {
            this.plcode = plcode;
        }

        public void setChargingPeriodAdjustmentReference(String chargingPeriodAdjustmentReference) {
            this.chargingPeriodAdjustmentReference = chargingPeriodAdjustmentReference;
        }

        public void setRpcode(Long rpcode) {
            this.rpcode = rpcode;
        }

        public void setSdpId(Long sdpId) {
            this.sdpId = sdpId;
        }


}
