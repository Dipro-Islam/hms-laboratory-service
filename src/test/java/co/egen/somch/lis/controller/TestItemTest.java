package co.egen.somch.lis.controller;

import co.egen.somch.lis.LaboratoryServiceApplication;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestSampleDto;
import co.egen.somch.lis.dto.TestSampleSetupDto;
import co.egen.somch.lis.entity.AuthCredential;
import co.egen.somch.lis.service.testItem.TestItemSetupService;
import co.egen.somch.lis.service.testSample.TestSampleService;
import co.egen.somch.lis.service.testSampleContainerSetup.TestSampleContainerSetupService;
import co.egen.somch.lis.service.testTemplateSetup.TestTemplateSetupService;
import co.egen.somch.lis.utils.Constants;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestTemplate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = LaboratoryServiceApplication.class)
@AutoConfigureMockMvc
public class TestItemTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestSampleService testSampleService;

    @Autowired
    private TestTemplateSetupService testTemplateSetupService;

    @Autowired
    private TestItemSetupService testItemSetupService;

    @Autowired
    private TestSampleContainerSetupService testSampleContainerSetupService;
    private String authToken = "";

    @Before
    public void loadAuthenticateToken() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(SerializationFeature.WRAP_ROOT_VALUE, false);
        ObjectWriter ow = mapper.writer().withDefaultPrettyPrinter();
        String requestJson = ow.writeValueAsString(AuthCredential.builder().username("system-admin-0").password("123Abc").build());
        log.info("requestJson : {}", requestJson);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> request = new HttpEntity<>(requestJson, headers);
        String response = restTemplate.postForObject("http://116.68.206.158:9009/api/v1/authentication/employee/authenticate", request, String.class);
        log.info("Response {}", response);
        try {
            JSONObject jsonObject = new JSONObject(response);
            log.info("'accessToken': {}", jsonObject.getString("access_token"));
            this.authToken = jsonObject.getString("access_token");
        } catch (JSONException err) {
            log.error("Error", err.toString());
        }

    }

    @Test
    public void saveTestItem_shouldPass() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        TestSampleSetupDto testSampleSetupDto = testSampleService.getAllSampleSetup().get(0);
        TestSampleDto testSampleDto = new TestSampleDto();
        testSampleDto.setId(testSampleSetupDto.getId());

        TestItemDto testItemDto = new TestItemDto();
        testItemDto.setName("Blood Test");
        testItemDto.setItemId("test-001");
        testItemDto.setCode("test001");
        testItemDto.setEnabled(true);
        testItemDto.setTestSampleDto(testSampleDto);
        testItemDto.setTestTemplateDto(testTemplateSetupService.getAllTestTemplateSetup().get(0));
        testItemDto.setNormalReportTime(5);
        testItemDto.setUrgentReportTime(1);
        testItemDto.setTestSampleContainerDto(testSampleContainerSetupService.getAllTestSampleContainer().get(0));

       /* mockMvc.perform(post("/test-item-setup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(Constants.AUTHORIZATION, Constants.BEARER + this.authToken)
                        .content(mapper.writeValueAsString(testItemDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.itemName").value("Blood Test"))
                .andExpect(jsonPath("$.data.testItemCode").value("test001"))
                .andDo(print())
                .andDo(mvcResult -> log.info("deleting inserted with id {}", String.valueOf(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id"))))
                .andDo(mvcResult -> testItemSetupService
                  .deleteTestItemSetup(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id")));*/
    }

    @Test
    public void saveTestItem_shouldFail() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        TestSampleSetupDto testSampleSetupDto = testSampleService.getAllSampleSetup().get(0);
        TestSampleDto testSampleDto = new TestSampleDto();
        testSampleDto.setId(testSampleDto.getId());

        TestItemDto testItemDto = new TestItemDto();
        testItemDto.setName("Blood Test");
        testItemDto.setItemId("test-001");
        testItemDto.setCode("test001");
        testItemDto.setEnabled(true);
        testItemDto.setTestSampleDto(testSampleDto);
        testItemDto.setTestTemplateDto(testTemplateSetupService.getAllTestTemplateSetup().get(0));
        testItemDto.setNormalReportTime(5);
        testItemDto.setUrgentReportTime(1);
        testItemDto.setTestSampleContainerDto(testSampleContainerSetupService.getAllTestSampleContainer().get(0));

     /*   mockMvc.perform(post("/test-item-setup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(Constants.AUTHORIZATION, Constants.BEARER + this.authToken)
                        .content(mapper.writeValueAsString(testSampleSetupDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.itemName").value("Blood Test"))
                .andExpect(jsonPath("$.data.testItemCode").value("test0012"))
                .andDo(print())
                .andDo(mvcResult -> log.info("deleting inserted with id {}",
                  String.valueOf(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id"))))
                .andDo(mvcResult -> testItemSetupService.deleteTestItemSetup(
                  new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id")));*/
    }


}
