package api.cms.adapters.resources;

import api.cms.adapters.services.ContractReadService;
import api.cms.domain.ContractRead.ContractReadResponse;
import api.cms.domain.Money;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;
import java.util.GregorianCalendar;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;

class ContractReadResourceTest {
    @InjectMocks
    ContractReadService contractReadService;

    ContractReadResponse response;

    @BeforeEach
    void setUp() throws DatatypeConfigurationException {
        response = new ContractReadResponse();
        response.setAccPackId(12345L);
        response.setFirstCsId(67890L);
        response.setFirstCsIdPub("FIRST_CS_ID_PUB");
        response.setCsId(11111L);
        response.setCsIdPub("CS_ID_PUB");
        response.setContractTypeId(22222L);

        GregorianCalendar gcal = new GregorianCalendar();
        XMLGregorianCalendar xmlDate = DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);

        response.setCoTrialStartDate(xmlDate);
        response.setCommonRefData(true);
        response.setHomeBidGroupId(33333L);
        response.setForeignBidGroupId(44444L);
        response.setDescription("Contrat description");
        response.setSccode(55555L);
        response.setSccodePub("SCCODE_PUB");
        response.setPlcode(66666L);
        response.setPlcodePub("PLCODE_PUB");
        response.setRpcode(77777L);
        response.setRpcodePub("RPCODE_PUB");
        response.setExtProductId(88888L);
        response.setExtProductIdPub("EXT_PRODUCT_ID_PUB");
        response.setAltRpcode(99999L);
        response.setAltRpcodePub("ALT_RPCODE_PUB");
        response.setPendingRpcode(101010L);
        response.setPendingRpcodePub("PENDING_RPCODE_PUB");
        response.setCoStmedno("STMEDNO_EXAMPLE");

        response.setCoArchive(false);
        response.setCoOpDir(true);
        response.setCoPstnDir(false);

        response.setCoStatus(BigInteger.valueOf(1));
        response.setCoPendingStatus(BigInteger.valueOf(2));

        response.setCoLastReason(202020L);
        response.setReason(303030L);

        response.setCoPendingDate(xmlDate);
        response.setCoLastStatusChangeDate(xmlDate);
        response.setCoModdate(xmlDate);
        response.setCoEntdate(xmlDate);
        response.setCoActivated(xmlDate);
        response.setCoTrialEndDate(xmlDate);
        response.setCoExpirDate(xmlDate);
        response.setCoSignedDate(xmlDate);
        response.setNextCutOffDate(xmlDate);
        response.setLastCutOffDate(xmlDate);
        response.setLastNotificationDate(xmlDate);
        response.setChargeStartDate(xmlDate);
        response.setEarliestEndDate(xmlDate);
        response.setIvrBarringDate(xmlDate);
        response.setRefillBarredUntil(xmlDate);

        response.setCurrencyId(404040L);
        response.setCurrencyIdPub("CURRENCY_ID_PUB");
        response.setContractRequest(505050L);
        response.setAnPackageId(606060L);
        response.setAnPackageIdPub("AN_PACKAGE_ID_PUB");
        response.setPreratedTapRp(true);
        response.setCoType("Contract Type Example");
        response.setCoNonexplServPaymentType("Non-expl serv payment type example.");
        response.setCoId(707070L);
        response.setCoIdPub("CO_ID_PUB");
        response.setSubmId(808080L);
        response.setSubmIdPub("SUBM_ID_PUB");
        response.setCallDetail("Call detail example.");
        response.setUserinstallationAdr(true);
        response.setBmId(909090L);
        response.setBmIdPub("BM_ID_PUB");
        response.setNotificationMediumId(100100L);
        response.setNotificationMediumIdPub("NOTIFICATION_MEDIUM_ID_PUB");
        response.setChargingPeriodAdjustmentReference("Charging period adjustment reference example.");
        response.setCoEquipmentStatus("Equipment Status Example");

        response.setIvrLangId(111111L);
        response.setIvrLangIdPub("IVR_LANG_ID_PUB");
        response.setPendingIvrLangId(222222L);
        response.setPendingIvrLangIdPub("PENDING_IVR_LANG_ID_PUB");
        response.setMarkedForRerating(false);
        response.setCurrentRpcode(333333L);
        response.setCurrentRpcodePub("CURRENT_RPCODE_PUB");

        Money mainAccount = new Money();
        mainAccount.setAmount(100.50);
        mainAccount.setCurrency("EUR");
        response.setMainAccount1(mainAccount);

        response.setPromotionPlanId(444444L);
        response.setPromotionPlanCode("PROMOTION_PLAN_CODE");
        response.setSdpId(555555L);
        response.setSvpFile("SVP_FILE_EXAMPLE");
    }

    @Test
    void contractReadCoId() throws Exception {
        contractReadService = Mockito.mock(ContractReadService.class);
        Long coId=1L;
        when(contractReadService.contractReadServiceCoId(coId)).thenReturn(response);
        given()
                .queryParam("coId",coId)
                .when().get("/cms/contractRead?coId="+coId)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
        ;
    }

    @Test
    void contractReadMsIsdn() throws Exception {
        contractReadService = Mockito.mock(ContractReadService.class);
        String msisdn="320000000";
        when(contractReadService.contractReadServiceMsisdn(msisdn)).thenReturn(response);
        given()
                .when().get("/cms/contractRead?msisdn="+msisdn)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
        ;
    }
}