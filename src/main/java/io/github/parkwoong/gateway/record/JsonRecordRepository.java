package io.github.parkwoong.gateway.record;

import org.springframework.data.jpa.repository.JpaRepository;
public interface JsonRecordRepository extends JpaRepository<JsonRecord, String> {}
