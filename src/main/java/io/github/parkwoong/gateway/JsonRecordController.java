package io.github.parkwoong.gateway;

import io.github.parkwoong.gateway.record.JsonRecord;
import io.github.parkwoong.gateway.record.JsonRecordRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JsonRecordController {
    private final JsonRecordRepository repository;

    public JsonRecordController(JsonRecordRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/api/records")
    public JsonRecord save(@RequestBody JsonRecord record) {
        return repository.save(record);
    }

    @GetMapping("/api/records/{id}")
    public ResponseEntity<JsonRecord> get(@PathVariable String id) {
        return repository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
