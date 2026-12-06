package io.github.parkwoong.gateway;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import io.github.parkwoong.gateway.record.JsonRecord;
import io.github.parkwoong.gateway.record.JsonRecordRepository;

import lombok.RequiredArgsConstructor;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.TestConstructor;

import java.util.Collections;

@SpringBootTest
@AutoConfigureMockMvc
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
@RequiredArgsConstructor
class ConverterTest {
    private final JsonRecordRepository repository;
    private final MockMvc mvc;
    private final JdbcTemplate jdbc;

    @Test
    void savesAndReadsJsonMap() {
        JsonRecord row = new JsonRecord();
        row.setId("sample");
        row.setAttributes(Collections.<String, Object>singletonMap("sample", "value"));
        repository.saveAndFlush(row);
        assertEquals("{\"sample\":\"value\"}",
                jdbc.queryForObject("select attributes from json_record where id = ?", String.class, "sample"));
        JsonRecord found = repository.findById("sample").orElseThrow(IllegalStateException::new);
        assertEquals("value", found.getAttributes().get("sample"));
    }

    @Test
    void savesAndReadsThroughApi() throws Exception {
        mvc.perform(post("/api/records")
                        .contentType("application/json")
                        .content("{\"id\":\"api-sample\",\"attributes\":{\"page\":1}}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.attributes.page").value(1));
        mvc.perform(get("/api/records/api-sample"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.attributes.page").value(1));
    }
}
