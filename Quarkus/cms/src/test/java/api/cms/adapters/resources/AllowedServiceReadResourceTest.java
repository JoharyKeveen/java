package api.cms.adapters.resources;

import api.cms.adapters.services.AllowedServiceReadService;
import api.cms.domain.AllowedServiceRead.*;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@QuarkusTest
class AllowedServiceReadResourceTest {
    @InjectMock
    AllowedServiceReadService allowedServicesReadService;

    AllowedServicesReadResponse allowedServicesReadResponse;
    ListSpCodeResponse listSpCodeResponse;
    ListSpCodeListpartResponse listSpCodeListpartResponse;
    ListSnCodeResponse listSnCodeResponse;
    ListSnCodeListpartResponse listSnCodeListpartResponse;

    @BeforeEach
    void setUp()
    {
        listSnCodeListpartResponse = new ListSnCodeListpartResponse();
        listSnCodeListpartResponse.setSncode(4L);
        listSnCodeListpartResponse.setSncodePub("Test SncodePub");
        listSnCodeListpartResponse.setServiceParamerterInd(true);
        List<ListSnCodeListpartResponse> listSnCodeListpartResponseList = new ArrayList<ListSnCodeListpartResponse>();
        listSnCodeListpartResponseList.add(listSnCodeListpartResponse);

        listSnCodeResponse = new ListSnCodeResponse();
        listSnCodeResponse.setItem(listSnCodeListpartResponseList);

        listSpCodeListpartResponse = new ListSpCodeListpartResponse();
        listSpCodeListpartResponse.setSpcode(3L);
        listSpCodeListpartResponse.setSpcodePub("Test SpcodePub");
        listSpCodeListpartResponse.setListSnCode(listSnCodeResponse);
        List<ListSpCodeListpartResponse> listSpCodeListpartResponseList = new ArrayList<ListSpCodeListpartResponse>();
        listSpCodeListpartResponseList.add(listSpCodeListpartResponse);

        listSpCodeResponse = new ListSpCodeResponse();
        listSpCodeResponse.setItem(listSpCodeListpartResponseList);

        allowedServicesReadResponse = new AllowedServicesReadResponse();
        allowedServicesReadResponse.setRpcode(1L);
        allowedServicesReadResponse.setRpcodePub("Test RpcodePub");
        allowedServicesReadResponse.setRpVscode(2L);
        allowedServicesReadResponse.setListSpCode(listSpCodeResponse);

    }

    @Test
    void allowedServicesRead() throws Exception {
        Long rpCode=1L;
        Long rpVscode=2L;
        when(allowedServicesReadService.allowedServicesReadService(rpCode,rpVscode)).thenReturn(allowedServicesReadResponse);
        given()
                .when().get("/cms/allowedServicesRead?rpCode=" + rpCode + "&adrType=" + rpVscode)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("rpcode", is(1))
                .body("rpcodePub", is("Test RpcodePub"))
                .body("rpVscode", is(2))
                .body("listSpCode.item[0].spcode", is(3))
                .body("listSpCode.item[0].spcodePub", is("Test SpcodePub"))
                .body("listSpCode.item[0].listSnCode.item[0].sncode", is(4))
                .body("listSpCode.item[0].listSnCode.item[0].sncodePub", is("Test SncodePub"))
                .body("listSpCode.item[0].listSnCode.item[0].serviceParamerterInd", is(true));
        Mockito.verify(allowedServicesReadService).allowedServicesReadService(rpCode,rpVscode);
    }
}