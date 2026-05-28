package com.client;

import api.cms.config.LogWrite;
import core.ResponseCode;
import com.client.lib.cms.contract.ContractsSearchService;
import com.client.lib.cms.services.*;
import com.client.lib.ericsson.ws_cil_5.addressread.AddressReadResponse;
import com.client.lib.ericsson.ws_cil_5.allowedrateplansread.AllowedRateplansReadResponse;
import com.client.lib.ericsson.ws_cil_5.allowedservicesread.AllowedServicesReadResponse;
import com.client.lib.ericsson.ws_cil_5.contractbundleread.ContractBundleReadResponse;
import com.client.lib.ericsson.ws_cil_5.contractinforead.ContractInfoReadResponse;
import com.client.lib.ericsson.ws_cil_5.contractread.ContractReadResponse;
import com.client.lib.ericsson.ws_cil_5.contractserviceparametersread.ContractServiceParametersReadResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsListpartResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsResponse;
import com.client.lib.ericsson.ws_cil_5.contractssearch.ContractsSearchResponse;
import com.client.lib.ericsson.ws_cil_5.customerinforead.CustomerInfoReadResponse;
import com.client.lib.ericsson.ws_cmi_5.contractdevicesread.ContractDevicesReadResponse;
import com.client.lib.ericsson.ws_cmi_5.contractserviceparametershistoryread.ContractServiceParametersHistoryReadResponse;
import com.client.lib.ericsson.ws_reponse.WsReponse;
import io.vertx.core.http.HttpServerRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.*;
import java.util.List;


public class CMSClient {

    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public CMSClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }
    //AddressRead
    public AddressReadResponse getAdressByMsisdn(String msisdn, HttpServerRequest request) throws Exception {
            soapConnectionFactory = SOAPConnectionFactory.newInstance();
            soapConnection = soapConnectionFactory.createConnection();

            long duration                     = System.currentTimeMillis();
            SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                    null,null,null,CMSUser, CMSPassword), CMSUrl);
            LogWrite.writeLog(
                    msisdn,
                    request.absoluteURI(),
                    duration,
                    request.response().getStatusMessage(),
                    request.response().getStatusCode(),
                    "SOAP CALL|ContractsSearchCurrent",
                    request.host(),
                    request.headers().get("ORIGIN")
            );

            JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            Document document = soapResponse.getSOAPBody().extractContentAsDocument();
            ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
            ContractsResponse contracts = contractsSearchResponse.getContracts();
            List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
            ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();

            contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
            for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
                if (currentContractListpartResponse.isCurrentDn()) {
                    contractListpartResponse = currentContractListpartResponse;
                    break;
                }
            }
            soapConnection.close();
            if (contractListpartResponse.getCsId() != null) {
                return getAdressByCsId(contractListpartResponse.getCsId(),request);
            }
        return null;
    }

    public AddressReadResponse getAdressByCsId(Long csId, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

         long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(AddressReadService.createSOAPRequest(csId, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                csId.toString(),
                request.absoluteURI(),
                duration,
                request.toString(),
                request.response().getStatusCode(),
                "AdressRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse = new SoapCallResponse();
        return (AddressReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,AddressReadResponse.class);
    }

    //contractInfoREad
    public ContractInfoReadResponse getContractInfoReadByMsisdn(String msisdn, HttpServerRequest request) throws Exception {
        ContractInfoReadResponse contractInfoReadResponse = new ContractInfoReadResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );

        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getCoId() != null) {
            return getContractInfoReadByCoId(contractListpartResponse.getCoId(),request);
        }
        return null;
    }

    public ContractInfoReadResponse getContractInfoReadByCoId(Long coId, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractInfoReadService.createSOAPRequest(coId, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                coId.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractInfoRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse =new SoapCallResponse();
        return (ContractInfoReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractInfoReadResponse.class);
    }

    //customerInfoRead

    public CustomerInfoReadResponse getCustomerInfoReadByMsisdn(String msisdn, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );

        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getCsId() != null) {
            return getCustomerInfoReadByCsId(contractListpartResponse.getCsId(),request);
        }
        return null;
    }

    public CustomerInfoReadResponse getCustomerInfoReadByCsId(Long csId, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(CustomerInfoReadService.createSOAPRequest(csId, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                csId.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|CustomerInfoRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse =new SoapCallResponse();
        return (CustomerInfoReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,CustomerInfoReadResponse.class);
    }

    //contractRead

    public ContractReadResponse getContractReadByMsisdn(String msisdn, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );

        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getCoId() != null) {
            return getContractReadByCoId(contractListpartResponse.getCoId(),request);
        }
        return null;
    }

    public ContractReadResponse getContractReadByCoId(Long coId,HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractReadService.createSOAPRequest(coId, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                coId.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse =new SoapCallResponse();
        return (ContractReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractReadResponse.class);
    }

    public AllowedRateplansReadResponse getAllowedRateplansReadByMsisdn(String msisdn, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );

        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getPaymentMethodInd() != null) {
            return getAllowedRateplansReadByPaymentMethod(contractListpartResponse.getPaymentMethodInd(),request);
        }
        return null;
    }

    public AllowedRateplansReadResponse getAllowedRateplansReadByPaymentMethod(String paymentMethodInd, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceAllowedRateplansRead.createSOAPRequest(paymentMethodInd, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                paymentMethodInd,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|AllowedRateplansRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse = new SoapCallResponse();
        return (AllowedRateplansReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,AllowedRateplansReadResponse.class);
    }

    public AllowedServicesReadResponse getAllowedServicesReadByMsisdn(String msisdn, Long rpVscode, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );

        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getRpcode() != null) {
            return getAllowedServicesReadByCode(contractListpartResponse.getRpcode(),rpVscode, request);
        }
        return null;
    }

    public AllowedServicesReadResponse getAllowedServicesReadByCode(Long rpCode, Long rpVscode, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceAllowedServicesRead.createSOAPRequest(rpCode,rpVscode, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                rpCode.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|AllowedServicesRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse =new SoapCallResponse();
        return (AllowedServicesReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,AllowedServicesReadResponse.class);
    }

    public ContractBundleReadResponse getcontractBundleReadByMsisdn(String msisdn,HttpServerRequest request) throws Exception {
        ContractBundleReadResponse contractBundleReadResponse = new ContractBundleReadResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );

        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getCoId() != null) {
            return getcontractBundleReadByCoId(contractListpartResponse.getCoId(),request);

        }
        return null;
    }

    public ContractBundleReadResponse getcontractBundleReadByCoId(Long coId, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceContractBundleRead.createSOAPRequest(coId, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                coId.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractBundleRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse =new SoapCallResponse();
        return (ContractBundleReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractBundleReadResponse.class);
    }



    public ContractServiceParametersHistoryReadResponse getContractServiceParametersHistoryReadByMsisdn(String msisdn, Long sncode, Long profileId,HttpServerRequest request) throws Exception {
        ContractServiceParametersHistoryReadResponse contractServiceParametersHistoryReadResponse = new ContractServiceParametersHistoryReadResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(null,msisdn,null, null,null,null,
                null,null,null,CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );


        JAXBContext jaxbContext = JAXBContext.newInstance(ContractsSearchResponse.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();
        ContractsSearchResponse contractsSearchResponse = (ContractsSearchResponse) unmarshaller.unmarshal(document);
        ContractsResponse contracts = contractsSearchResponse.getContracts();
        List<ContractsListpartResponse> contractsListpartResponseList = contracts.getItem();
        ContractsListpartResponse contractListpartResponse = new ContractsListpartResponse();
        contractListpartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        for (ContractsListpartResponse currentContractListpartResponse : contractsListpartResponseList) {
            if (currentContractListpartResponse.isCurrentDn()) {
                contractListpartResponse = currentContractListpartResponse;
                break;
            }
        }
        soapConnection.close();
        if (contractListpartResponse.getCoId() != null) {
            return getContractServiceParametersHistoryReadByCoId(contractListpartResponse.getCoId(),sncode, profileId, request);
        }
        return null;
    }

    public ContractServiceParametersHistoryReadResponse getContractServiceParametersHistoryReadByCoId(Long coId, Long sncode,Long profileId, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceContractServiceParametersHistoryRead.createSOAPRequest(coId,sncode, profileId, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                coId.toString(),
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractServiceParametersHistoryRead",
                request.host(),
                request.headers().get("ORIGIN")
        );

        JAXBContext jaxbContext = JAXBContext.newInstance(ContractServiceParametersReadResponse.class);
        SoapCallResponse soapCallResponse = new SoapCallResponse();
        return (ContractServiceParametersHistoryReadResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractServiceParametersHistoryReadResponse.class);
    }
    //contractSearch
    public ContractsListpartResponse contractsSearchService(String csIdPub,String msisdn,String stmedno,Long csId,Long coStatus,Long srchCount,String dirnum,String searcher, String adrEmail,HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ContractsSearchService.createSOAPRequest(csIdPub,msisdn,stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearchCurrent",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse = new SoapCallResponse();
        ContractsSearchResponse contractsSearchResponse    = (ContractsSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractsSearchResponse.class);
        WsReponse contractListPartResponse = new ContractsListpartResponse();
        try {
            contractListPartResponse = contractsSearchResponse.getContracts().getItem().get(0);
        }catch (Exception e){
            e.getCause();
        }
        for(ContractsListpartResponse contracts : contractsSearchResponse.getContracts().getItem())
        {
            if (contracts.isCurrentDn())
            {
                contractListPartResponse = contracts;
                break;
            }
        }

        soapConnection.close();
        contractListPartResponse.setFaultString(ResponseCode.OK.getDesc());
        contractListPartResponse.setResponseCode(ResponseCode.OK.getCode());

        return (ContractsListpartResponse) contractListPartResponse;
    }


    public ContractsSearchResponse contractsSearchAll(String csIdPub,String msisdn,String stmedno,Long csId,Long coStatus,Long srchCount,String dirnum,String searcher, String adrEmail, HttpServerRequest request) throws Exception {
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration                     = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(
                ContractsSearchService.createSOAPRequest(csIdPub,msisdn,stmedno,csId,coStatus,srchCount,dirnum,searcher, adrEmail, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                msisdn,
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|ContractsSearch",
                request.host(),
                request.headers().get("ORIGIN")
        );

        SoapCallResponse soapCallResponse = new SoapCallResponse();
        return (ContractsSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,ContractsSearchResponse.class);
    }


}
