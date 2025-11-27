package com.ramon.cep_api.repository;

import com.ramon.cep_api.entity.ConsultaLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaRepository extends JpaRepository<ConsultaLog, Long> {
}
