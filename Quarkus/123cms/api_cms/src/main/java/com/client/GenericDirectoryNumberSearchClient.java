package com.client;

import api.cms.config.LogWrite;
import com.client.lib.cms.services.ServiceGenericDirectoryNumberSearch;
import com.client.lib.ericsson.ws_cil_5.genericDirectoryNumberSearchService.*;
import io.vertx.core.http.HttpServerRequest;

import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import java.math.BigInteger;

public class GenericDirectoryNumberSearchClient {
    String CMSUrl;
    String CMSUser;
    String CMSPassword;
    SOAPConnectionFactory soapConnectionFactory;
    SOAPConnection soapConnection;

    public GenericDirectoryNumberSearchClient(String CMSUrl, String CMSUser, String CMSPassword) throws SOAPException {
        this.CMSUrl = CMSUrl;
        this.CMSUser = CMSUser;
        this.CMSPassword = CMSPassword;
    }

    public  GenericDirectoryNumberSearchResponse getGenericDirectoryNumberSearch(String dirnum,StatusesRequest dnstatus, Long plcode, Long npcode, Long submId, Long csId, Long hlcode,DntypesRequest dntypes, BigInteger searchCount,HttpServerRequest request) throws Exception {
        DirectorynumbersListpartResponse directorynumbersListpartResponse = new DirectorynumbersListpartResponse();
        StatusesRequest statusesRequest = new StatusesRequest();
        GenericDirectoryNumberSearchResponse genericDirectoryNumberSearchResponse = getGenericDirectoryNumberSearchByAttribut
                (dirnum, plcode, npcode, submId, null, null, null, hlcode, null, null, null
                        , null, null, null, null, null, null, null, null, null, null
                        , null, null, null, dntypes, dnstatus, searchCount, null, null, null
                        , null, null,request);
        return genericDirectoryNumberSearchResponse;
    }

    public  GenericDirectoryNumberSearchResponse getGenericDirectoryNumberSearchByAttribut(String dirnum, Long plcode, Long npcode, Long submId, String npcodePub,
                                                                                           String plcodePub, String submIdPub, Long hlcode, String hlcodePub, Long hmcode, String hmcodePub, Long vpnId, String vpnIdPub, String prefix,
                                                                                           String publicDnNum, Long publicNpcode, String publicNpcodePub, Long sncode, String sncodePub, Boolean requiredMappingRule, Boolean searchBlock,
                                                                                           BigInteger minBlkSize, BigInteger maxBlkSize, ParameterValuesRequest parameterValues, DntypesRequest dntypes, StatusesRequest statuses,
                                                                                           BigInteger searchCount, Boolean reservation, Long csId, String csIdPub, Long rscode, String rscodePub, HttpServerRequest request) throws Exception {

        SoapCallResponse soapCallResponse=new SoapCallResponse();
        soapConnectionFactory = SOAPConnectionFactory.newInstance();
        soapConnection = soapConnectionFactory.createConnection();

        long duration = System.currentTimeMillis();
        SOAPMessage soapResponse = soapConnection.call(ServiceGenericDirectoryNumberSearch.createSOAPRequest( dirnum,  plcode,  npcode,  submId,  npcodePub,
                 plcodePub,  submIdPub,  hlcode,  hlcodePub,  hmcode,  hmcodePub,  vpnId,  vpnIdPub,  prefix,
                 publicDnNum,  publicNpcode,  publicNpcodePub,  sncode,  sncodePub,  requiredMappingRule,  searchBlock,
                 minBlkSize,  maxBlkSize,  parameterValues,  dntypes,  statuses,
                 searchCount,  reservation,  csId,  csIdPub,  rscode,  rscodePub, CMSUser, CMSPassword), CMSUrl);
        LogWrite.writeLog(
                request.absoluteURI(),
                duration,
                request.response().getStatusMessage(),
                request.response().getStatusCode(),
                "SOAP CALL|GenericDirectoryNumberSearch",
                request.host(),
                request.headers().get("ORIGIN")
        );

        return (GenericDirectoryNumberSearchResponse) soapCallResponse.callSoapResponse(soapResponse,soapConnection,GenericDirectoryNumberSearchResponse.class);

    }

}
