package api.cms.adapters.resources;

import api.cms.adapters.services.AddressReadService;
import api.cms.domain.AddressRead.AddressReadRequest;
import api.cms.domain.AddressRead.AddressReadResponse;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import io.quarkus.test.InjectMock;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static io.restassured.RestAssured.given;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.hamcrest.Matchers.is;

@QuarkusTest
class AddressReadResourceTest {

    @InjectMock
    AddressReadService addressReadService;

    @Test
    void addressRead() {
            Long csId = 12345L;

            AddressReadResponse mockResponse = new AddressReadResponse();
            mockResponse.setAdrSeq(1L);
            mockResponse.setAdrRoles("role");
            mockResponse.setAdrJurTaxOverridden(false);
            mockResponse.setAdrTempbillOverridden(false);
            mockResponse.setTtlId(4L);
            mockResponse.setTtlIdPub("pub");
            mockResponse.setAdrLname("Lname");
            mockResponse.setAdrZip("101");
            mockResponse.setAdrName("-");
            mockResponse.setAdrFname("Fname");
            mockResponse.setAdrStreet("-");
            mockResponse.setAdrStreetno("-");
            mockResponse.setAdrCity("Antananarivo");
            mockResponse.setLngCode(3L);
            mockResponse.setLngCodePub("FR");
            mockResponse.setAdrUrgent(true);
            mockResponse.setAdrForward(true);
            mockResponse.setAdrTaxno("0");
            mockResponse.setAdrCompno("0");
            mockResponse.setIdtypeCode(5L);
            mockResponse.setAdrCusttype("B");
            mockResponse.setMasCode(1L);
            mockResponse.setMasCodePub("SING");
            mockResponse.setAdrNationality(127L);
            mockResponse.setAdrNationalityPub("MDG");
            mockResponse.setAdrEmployee(false);
            mockResponse.setCsId(1236548956L);
            mockResponse.setCsIdPub("CUST1236548956");
            mockResponse.setCountryId(127L);
            mockResponse.setCountryIdPub("MDG");

            when(addressReadService.addressRead(any(AddressReadRequest.class))).thenReturn(mockResponse);

            given()
                    .when().get("/cms/addressRead?csId=" + csId)
                    .then()
                    .statusCode(200)
                    .contentType(ContentType.JSON)
                    .body("adrSeq", is(1))
                    .body("adrLname", is("Lname"))
                    .body("ttlId", is(4))
                    .body("adrRoles", is("role"))
                    .body("ttlIdPub", is("pub"))
                    .body("adrZip", is("101"))
                    .body("adrJurTaxOverridden", is(false))
                    .body("adrTempbillOverridden", is(false))
                    .body("adrName", is("-"))
                    .body("adrFname", is("Fname"))
                    .body("adrStreet", is("-"))
                    .body("adrStreetno", is("-"))
                    .body("adrCity", is("Antananarivo"))
                    .body("lngCode", is(3))
                    .body("lngCodePub", is("FR"))
                    .body("adrUrgent", is(true))
                    .body("adrForward", is(true))
                    .body("adrTaxno", is("0"))
                    .body("adrCompno", is("0"))
                    .body("idtypeCode", is(5))
                    .body("adrCusttype", is("B"))
                    .body("masCode", is(1))
                    .body("masCodePub", is("SING"))
                    .body("adrNationality", is(127))
                    .body("adrNationalityPub", is("MDG"))
                    .body("adrEmployee", is(false))
                    .body("csId", is(1236548956))
                    .body("csIdPub", is("CUST1236548956"))
                    .body("countryId", is(127))
                    .body("countryIdPub", is("MDG"))
            ;
        Mockito.verify(addressReadService).addressRead(any(AddressReadRequest.class));
    }

    @Test
    void addressReadInvalidCsId() {
        Long invalidCsId = -1L;

        when(addressReadService.addressRead(any(AddressReadRequest.class)))
                .thenThrow(new RuntimeException("Invalid csId"));

        given()
                .when().get("/cms/addressRead?csId=" + invalidCsId)
                .then()
                .statusCode(Response.Status.INTERNAL_SERVER_ERROR.getStatusCode())
                .contentType(ContentType.JSON);
        Mockito.verify(addressReadService).addressRead(any(AddressReadRequest.class));
    }
}