package api.cms.adapters.resources;

import api.cms.adapters.services.AddressWriteService;
import api.cms.domain.AddressWrite.AddressWriteResponse;
import api.cms.domain.AddressWrite.ModAddressWrite;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

@QuarkusTest
class AddressWriteResourceTest {
    @InjectMock
    AddressWriteService addressWriteService;

    ModAddressWrite modAddressWrite;
    AddressWriteResponse addressWriteResponse;

    @BeforeEach
    void setUp()
    {
        modAddressWrite = new ModAddressWrite();
        modAddressWrite.setCsId(1L);
        modAddressWrite.setCsIdPub("Test csIdPub");
        modAddressWrite.setAdrBirthdt(new Date());
        modAddressWrite.setAdrStreet("Test street");
        modAddressWrite.setAdrZip("Test zip");
        modAddressWrite.setAdrCity("Test city");
        modAddressWrite.setAdrSex("Test adrSex");
        modAddressWrite.setAdrNationalityPub("Test adrNationalityPub");
        modAddressWrite.setMasCodePub("Test masCodePub");
        modAddressWrite.setTtlIdPub("Test ttlIdPub");
        modAddressWrite.setAdrFname("Test adrFname");
        modAddressWrite.setAdrLname("Test adrLname");
        modAddressWrite.setAdrJbdes("Test adrJbdes");
        modAddressWrite.setAdrEmail("Test adrEmail");
        modAddressWrite.setIdtypeCode(2L);
        modAddressWrite.setAdrIdno("Test adrIdno");
        modAddressWrite.setCountryId(3L);
        modAddressWrite.setCountryIdPub("Test countryIdPub");
        modAddressWrite.setAdrStreetno("Test streetno");
        modAddressWrite.setAdrNationality(4L);
        modAddressWrite.setAdrNationalityPub("Test adrNationalityPub");
        modAddressWrite.setAdrPhn1Area("Test adrPhn1Area");
        modAddressWrite.setAdrPhn2Area("Test adrPhn2Area");
        modAddressWrite.setAdrPhn1("Test adrPhn1");
        modAddressWrite.setAdrPhn2("Test adrPhn2");

        addressWriteResponse = new AddressWriteResponse();
        addressWriteResponse.setAdrSeq(1L);
        addressWriteResponse.setFaultcode("no");
        addressWriteResponse.setResponseCode(200);
        addressWriteResponse.setFaultString("no");
    }

    @Test
    void addressWrite() {
        try {
            when(addressWriteService.addressWriteService(modAddressWrite)).thenReturn(addressWriteResponse);
            given()
                    .contentType(ContentType.JSON)
                    .body(modAddressWrite)
                    .when()
                    .post("/cms/addressWrite")
                    .then()
                    .statusCode(204)
                    .contentType(ContentType.JSON);
        } catch (Exception e) {
            e.printStackTrace();
            fail("Test failed due to an unexpected exception: " + e.getMessage());
        }
    }
}
