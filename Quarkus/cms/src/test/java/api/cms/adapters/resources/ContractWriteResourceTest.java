package api.cms.adapters.resources;

import api.cms.adapters.services.ContractWriteService;
import api.cms.domain.ContractWrite.ContractWriteResponse;
import api.cms.domain.ContractWrite.ModContractWrite;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@QuarkusTest
class ContractWriteResourceTest {
    @InjectMock
    ContractWriteService contractWriteService;

    ModContractWrite modContractWrite;
    ContractWriteResponse contractWriteResponse;

    @BeforeEach
    void setUp() {
        contractWriteResponse = new ContractWriteResponse();
        contractWriteResponse.setAutoassignedservices(null);
        contractWriteResponse.setFaultcode("false");
        contractWriteResponse.setResponseCode(1);
        contractWriteResponse.setFaultString("false");

        modContractWrite = new ModContractWrite();
        modContractWrite.setMsisdn("Test msisdn");
        modContractWrite.setCoId(1L);
        modContractWrite.setReason(2L);
        modContractWrite.setStmedno("Test stmedno");
        modContractWrite.setCoStatus(4L);
        modContractWrite.setCoDevRetention(5L);
        modContractWrite.setIvrLangId(6L);
    }

    @Test
    void contractWrite() throws Exception {
        when(contractWriteService.contractWriteServices(modContractWrite)).thenReturn(contractWriteResponse);
        given()
                .contentType(ContentType.JSON)
                .body(modContractWrite)
                .when()
                .put("/cms/contractWrite")
                .then()
                .statusCode(204)
                .contentType(ContentType.JSON);
    }
}