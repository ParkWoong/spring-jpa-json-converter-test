package io.github.parkwoong.gateway.record;

import io.github.parkwoong.gateway.config.HashMapConverter;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "json_record")
public class JsonRecord {
    @Id
    private String id;

    @Convert(converter = HashMapConverter.class)
    private Map<String, Object> attributes;
}
