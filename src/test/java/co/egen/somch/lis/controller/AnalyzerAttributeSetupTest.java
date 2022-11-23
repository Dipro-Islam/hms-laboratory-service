package co.egen.somch.lis.controller;

import co.egen.somch.lis.LaboratoryServiceApplication;
import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.entity.AuthCredential;
import co.egen.somch.lis.service.analyzer.AnalyzerService;
import co.egen.somch.lis.service.analyzerAttribute.AnalyzerAttributeService;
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
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestTemplate;

import javax.inject.Inject;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = LaboratoryServiceApplication.class)
@AutoConfigureMockMvc
public class AnalyzerAttributeSetupTest {
    @Inject
    private MockMvc mockMvc;

    @Inject
    private AnalyzerService analyzerService;

    @Inject
    private AnalyzerAttributeService analyzerAttributeService;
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
    public void savePathologyAnalyzerAttributeSetup_shouldPass() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        AnalyzerAttributeDto analyzerAttributeDto = new AnalyzerAttributeDto();
        analyzerAttributeDto.setAnalyzerDto(analyzerService.getByAnalyzerId("f23acb8e-7cd2-41d9-8577-63a22d9eaa5d"));
        analyzerAttributeDto.setAnalyzerAttributeCode("M-001");
        analyzerAttributeDto.setAnalyzerAttributeName("Mock Attribute");
        analyzerAttributeDto.setResultUnit("ml");
        analyzerAttributeDto.setNormalRange("20-30");
        mockMvc.perform(post("/analyzer-attribute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + this.authToken)
                        .content(mapper.writeValueAsString(analyzerAttributeDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.analyzerAttributeCode").value("M-001"))
                .andExpect(jsonPath("$.data.analyzerAttributeName").value("Mock Attribute"))
                .andDo(print())
                .andDo(mvcResult -> log.info("deleting inserted with id {}", String.valueOf(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id"))))
                .andDo(mvcResult -> analyzerAttributeService.delete(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id")));
    }

    @Test
    public void savePathologyAnalyzerAttributeSetup_shouldFail() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        AnalyzerAttributeDto analyzerAttributeDto = new AnalyzerAttributeDto();
        analyzerAttributeDto.setAnalyzerDto(analyzerService.getByAnalyzerId("f23acb8e-7cd2-41d9-8577-63a22d9eaa5d"));
        analyzerAttributeDto.setAnalyzerAttributeCode("M-001");
        analyzerAttributeDto.setAnalyzerAttributeName("Mock Attribute");
        analyzerAttributeDto.setResultUnit("ml");
        analyzerAttributeDto.setNormalRange("20-30");
        mockMvc.perform(post("/analyzer-attribute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + this.authToken)
                        .content(mapper.writeValueAsString(analyzerAttributeDto)))
                .andExpect(status().isOk())
                .andDo(mvcResult -> log.info("deleting inserted with id {}", String.valueOf(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id"))))
                .andDo(mvcResult -> analyzerAttributeService.delete(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id")))
                .andExpect(jsonPath("$.data.analyzerAttributeCode").value("M-002"))
                .andExpect(jsonPath("$.data.analyzerAttributeName").value("Mock Attributes"))
                .andDo(print())
        ;
    }


}
