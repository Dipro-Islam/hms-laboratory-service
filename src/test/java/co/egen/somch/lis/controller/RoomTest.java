package co.egen.somch.lis.controller;

import co.egen.somch.lis.LaboratoryServiceApplication;
import co.egen.somch.lis.entity.AuthCredential;
import co.egen.somch.lis.entity.Room;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.service.room.RoomService;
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
public class RoomTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RoomService roomService;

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
    public void saveRoomShouldPass() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        Room room = new Room()
                .setRoomCapacity("2")
                .setRoomName("Pathology Test room")
                .setGenderName("Male")
                .setDepartmentName("Biochemistry")
                .setRoomId("medicine-1001");
        mockMvc.perform(post("/room")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(Constants.AUTHORIZATION, Constants.BEARER + this.authToken)
                        .content(mapper.writeValueAsString(room)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.roomCapacity").value("2"))
                .andExpect(jsonPath("$.data.roomName").value("Pathology Test room"))
                .andExpect(jsonPath("$.data.genderName").value("Male"))
                .andExpect(jsonPath("$.data.departmentName").value("Biochemistry"))
                .andExpect(jsonPath("$.data.roomId").value("medicine-1001"))
                .andDo(print())
                .andDo(mvcResult -> log.info("deleting inserted with id {}", String.valueOf(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id"))))
                .andDo(mvcResult -> roomService.deleteRoomDto(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id")));
    }

    @Test
    public void saveRoomShouldFail() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        Room room = new Room()
                .setRoomCapacity("2")
                .setRoomName("Pathology Test room 1")
                .setGenderName("Male")
                .setDepartmentName("Biochemistry")
                .setRoomId("medicine-1001");
        mockMvc.perform(post("/room")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(Constants.AUTHORIZATION, Constants.BEARER + this.authToken)
                        .content(mapper.writeValueAsString(room)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.roomCapacity").value("2"))
                .andExpect(jsonPath("$.data.roomName").value("Pathology Test room"))
                .andExpect(jsonPath("$.data.genderName").value("Female"))
                .andExpect(jsonPath("$.data.departmentName").value("Biochemistry"))
                .andExpect(jsonPath("$.data.roomId").value("medicine-1001"))
                .andDo(print())
                .andDo(mvcResult -> log.info("deleting inserted with id {}", String.valueOf(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id"))))
                .andDo(mvcResult -> roomService.deleteRoomDto(new JSONObject(mvcResult.getResponse().getContentAsString()).getJSONObject("data").getString("id")));
    }
}
