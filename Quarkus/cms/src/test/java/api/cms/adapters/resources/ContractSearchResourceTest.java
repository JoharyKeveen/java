package api.cms.adapters.resources;

import api.cms.adapters.services.ContractSearchService;
import api.cms.domain.ContractsSearchService.*;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@QuarkusTest
class ContractSearchResourceTest {
    @InjectMock
    ContractSearchService contractSearchService;

    ContractsSearchResponse contractsSearchResponse;
    ContractsResponse contractsResponse;
    ContractsListpartResponse response;
    SalesChannelsResponse salesChannelsResponse;
    DirnumBlocksResponse dirnumBlocksResponse;
    DirnumBlocksListpartResponse dirnumBlocksListpartResponse;

    @BeforeEach
    void setUp() throws DatatypeConfigurationException {
        contractsSearchResponse = new ContractsSearchResponse();
        contractsSearchResponse.setResponseCode(200);
        contractsSearchResponse.setFaultcode("no");
        contractsSearchResponse.setFaultString("no");
        contractsSearchResponse.setSearchIsComplete(true);
        contractsSearchResponse.setContracts(contractsResponse);

        contractsResponse = new ContractsResponse();

        response = new ContractsListpartResponse();
        response.setContractTypeId(1L);
        response.setForeignPlcode(1001L);
        response.setHomeBidGroupId(2002L);
        response.setForeignBidGroupId(3003L);
        response.setLecCoId(4004L);
        response.setLecCoIdPub("LEC12345");
        response.setBuId(5005L);
        response.setCoStatus(BigInteger.valueOf(1));
        response.setCsCode("CS001");
        response.setDirnum("123456789");
        response.setAdrFname("John");
        response.setAdrLname("Doe");
        response.setAdrName("John Doe");
        response.setAdrStreet("Main Street");
        response.setAdrStreetno("123");
        response.setAdrZip("10000");
        response.setAdrCity("Sample City");
        response.setSubmId(6006L);
        response.setPlcode(7007L);
        response.setCoType("Standard");
        response.setVpnId(8008L);
        response.setExternalind(Boolean.TRUE);
        response.setRpcode(9009L);
        XMLGregorianCalendar coActivated = DatatypeFactory.newInstance().newXMLGregorianCalendar("2023-09-17");
        response.setCoActivated(coActivated);
        response.setPortNum("PORT123");
        response.setSmNum("SM123");
        response.setDevPortNum("DEV123");
        response.setCoId(10010L);
        response.setCoIdPub("CO12345");
        response.setMainCoId(11011L);
        response.setMainCoIdPub("MAINCO12345");
        response.setCsId(12012L);
        response.setCsIdPub("CS12345");
        response.setDescription("Test contract");
        response.setCurrentDn(Boolean.FALSE);
        response.setDnPending(Boolean.TRUE);
        response.setMarkedForRerating(Boolean.FALSE);
        response.setCsDealerid(13013L);
        response.setPaymentResp("PAYER123");
        response.setCsContrResp("CONTR123");
        response.setPaymentMethodInd("PM001");
        response.setCoTemplateId(14014L);
        response.setCoTemplateIdPub("TEMPLATE123");

        dirnumBlocksResponse =new DirnumBlocksResponse();

        dirnumBlocksListpartResponse = new DirnumBlocksListpartResponse();
        dirnumBlocksListpartResponse.setLowerExt("Test LowerExt");
        dirnumBlocksListpartResponse.setUpperExt("Test UpperExt");

        List<DirnumBlocksListpartResponse> listpartResponses=new ArrayList<DirnumBlocksListpartResponse>();
        listpartResponses.add(dirnumBlocksListpartResponse);

        dirnumBlocksResponse.setItem(listpartResponses);

        response.setDirnumBlocks(dirnumBlocksResponse);

        salesChannelsResponse= new SalesChannelsResponse();

        String salesChannel1 = "SALESCHANNEL_1";
        String salesChannel2 = "SALESCHANNEL_2";
        List<String> salesChannels = new ArrayList<String>();
        salesChannels.add(salesChannel1);
        salesChannels.add(salesChannel2);

        salesChannelsResponse.setSalesChannel(salesChannels);

        response.setSalesChannels(salesChannelsResponse);

        List<ContractsListpartResponse> listResponse=new ArrayList<ContractsListpartResponse>();
        listResponse.add(response);

        contractsResponse.setItem(listResponse);
    }

    @Test
    void contractsSearch() throws Exception {
        String csIdPub="";
        String msisdn="";
        String stmedno="";
        Long csId=1L;
        Long coStatus=2L;
        Long srchCount=3L;
        String dirnum="";
        String searcher="";
        String adrEmail="";

        when(contractSearchService.contractsSearch(csIdPub,msisdn,stmedno,csId,coStatus,srchCount,dirnum,searcher,adrEmail)).thenReturn(contractsSearchResponse);

        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/cms/contractsSearch?adrEmail="+adrEmail+"&coStatus="+coStatus+"&csId="+csId+"&csIdPub="+csIdPub+"&dirnum="+dirnum+"&msisdn="+msisdn+"&searcher="+searcher+"&srchCount="+srchCount+"&stmedno="+stmedno)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
        ;
    }
}