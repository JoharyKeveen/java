package api.cms.adapters.resources;

import api.cms.adapters.services.AllowedRateplansReadService;
import api.cms.domain.AddressRead.AddressReadRequest;
import api.cms.domain.AllowedRateplansRead.*;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.hamcrest.Matchers.is;

@QuarkusTest
class AllowedRateplansReadResourceTest {
    @InjectMock
    AllowedRateplansReadService allowedRateplansReadService;

    AllowedRateplansReadResponse allowedRateplansReadResponse;
    NumRpResponse numRpResponse;
    NumRpListpartResponse numRpListpartResponse;
    ContractedServicesListResponse contractedServicesListResponse;
    ContractedServicesListListpartResponse contractedServicesListListpartResponse;
    ServicepackagesListListpartResponse servicepackagesListListpartResponse;

    @BeforeEach
    void setUp() {
        ServicepackagesListResponse servicepackagesListResponse = new ServicepackagesListResponse();

        servicepackagesListListpartResponse = new ServicepackagesListListpartResponse();
        servicepackagesListListpartResponse.setSpcode(5L);
        servicepackagesListListpartResponse.setSpcodePub("Test SpcodePub");
        servicepackagesListListpartResponse.setSpDes("Test SpDes");
        servicepackagesListListpartResponse.setSpShdes("Test SpShdes");
        List<ServicepackagesListListpartResponse> servicepackagesListListpartResponses = new ArrayList<ServicepackagesListListpartResponse>();
        servicepackagesListListpartResponses.add(servicepackagesListListpartResponse);
        servicepackagesListResponse.setItem(servicepackagesListListpartResponses);

        contractedServicesListListpartResponse = new ContractedServicesListListpartResponse();
        contractedServicesListListpartResponse.setSncode(4L);
        contractedServicesListListpartResponse.setSncodePub("Test SncodePub");
        contractedServicesListListpartResponse.setSvDes("Test SvDes");
        contractedServicesListListpartResponse.setSvShdes("Test SvShdes");
        contractedServicesListListpartResponse.setServicepackagesList(servicepackagesListResponse);
        List<ContractedServicesListListpartResponse> contractedServicesListListpartResponses = new ArrayList<ContractedServicesListListpartResponse>();
        contractedServicesListListpartResponses.add(contractedServicesListListpartResponse);

        contractedServicesListResponse = new ContractedServicesListResponse();
        contractedServicesListResponse.setItem(contractedServicesListListpartResponses);

        numRpListpartResponse = new NumRpListpartResponse();
        numRpListpartResponse.setRpcode(2L);
        numRpListpartResponse.setRpcodePub("Test RpcodePub");
        numRpListpartResponse.setRpDes("Test RpDes");
        numRpListpartResponse.setRpShdes("Test RpShdes");
        numRpListpartResponse.setRpVscode(3L);
        numRpListpartResponse.setContractedServicesList(contractedServicesListResponse);
        List<NumRpListpartResponse> numRpListpartResponses = new ArrayList<NumRpListpartResponse>();
        numRpListpartResponses.add(numRpListpartResponse);

        numRpResponse = new NumRpResponse();
        numRpResponse.setItem(numRpListpartResponses);

        allowedRateplansReadResponse = new AllowedRateplansReadResponse();
        allowedRateplansReadResponse.setDefPrgRpCode(1L);
        allowedRateplansReadResponse.setNumRp(numRpResponse);
    }

    @Test
    void allowedRateplansRead() throws Exception {
        String paymentMethodInd ="";
        when(allowedRateplansReadService.allowedRateplansReadService(paymentMethodInd)).thenReturn(allowedRateplansReadResponse);
        given()
                .when().get("/cms/allowedRateplansRead?paymentMethodInd=" + paymentMethodInd)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("defPrgRpCode", is(1))
                .body("numRp.item[0].rpcode", is(2))
                .body("numRp.item[0].rpcodePub", is("Test RpcodePub"))
                .body("numRp.item[0].rpDes", is("Test RpDes"))
                .body("numRp.item[0].rpShdes", is("Test RpShdes"))
                .body("numRp.item[0].rpVscode", is(3))
                .body("numRp.item[0].contractedServicesList.item[0].sncode", is(4))
                .body("numRp.item[0].contractedServicesList.item[0].sncodePub", is("Test SncodePub"))
                .body("numRp.item[0].contractedServicesList.item[0].svDes", is("Test SvDes"))
                .body("numRp.item[0].contractedServicesList.item[0].svShdes", is("Test SvShdes"))
                .body("numRp.item[0].contractedServicesList.item[0].servicepackagesList.item[0].spcode", is(5))
                .body("numRp.item[0].contractedServicesList.item[0].servicepackagesList.item[0].spcodePub", is("Test SpcodePub"))
                .body("numRp.item[0].contractedServicesList.item[0].servicepackagesList.item[0].spDes", is("Test SpDes"))
                .body("numRp.item[0].contractedServicesList.item[0].servicepackagesList.item[0].spShdes", is("Test SpShdes"));
        Mockito.verify(allowedRateplansReadService).allowedRateplansReadService(paymentMethodInd);
    }
}