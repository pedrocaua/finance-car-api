package com.fincancecar.finance_car_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fincancecar.finance_car_api.model.Financiamento;

public interface FinanciamentoRepository extends JpaRepository<Financiamento, Long> {}
