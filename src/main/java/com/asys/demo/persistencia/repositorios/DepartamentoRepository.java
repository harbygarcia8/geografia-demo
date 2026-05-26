package com.asys.demo.persistencia.repositorios;

import com.asys.demo.persistencia.entidades.DepartamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<DepartamentoEntity, Long> {
}
