package com.fincancecar.finance_car_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fincancecar.finance_car_api.model.Cliente;
import com.fincancecar.finance_car_api.model.Financiamento;
import com.fincancecar.finance_car_api.model.Veiculo;
import com.fincancecar.finance_car_api.repository.FinanciamentoRepository;

@Service
public class FinanciamentoService {

    private final FinanciamentoRepository repo;

    public FinanciamentoService(FinanciamentoRepository repo) {
        this.repo = repo;
    }

    // --- CRUD ---
    public Financiamento salvar(Financiamento financiamento) {
        return repo.save(financiamento);
    }

    public List<Financiamento> listarTodos() {
        return repo.findAll();
    }

    public Optional<Financiamento> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }

    // --- Simulação de financiamento (mantida) ---
    public Financiamento calcularFinanciamento(Cliente cliente, Veiculo veiculo, int parcelas, double taxaJuros) {
        Financiamento f = new Financiamento(cliente, veiculo, parcelas, taxaJuros);

        // Cálculo da parcela
        double valorParcela = (veiculo.getPreco() * Math.pow(1 + taxaJuros, parcelas) * taxaJuros)
                             / (Math.pow(1 + taxaJuros, parcelas) - 1);
        f.setValorParcela(valorParcela);

        // Aprovação: parcela <= 30% da renda do cliente
        f.setAprovado(valorParcela <= cliente.getRendaMensal() * 0.3);

        return repo.save(f);
    }
}
