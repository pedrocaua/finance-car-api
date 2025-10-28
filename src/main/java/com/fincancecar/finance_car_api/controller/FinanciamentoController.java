package com.fincancecar.finance_car_api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fincancecar.finance_car_api.model.Cliente;
import com.fincancecar.finance_car_api.model.Financiamento;
import com.fincancecar.finance_car_api.model.Veiculo;
import com.fincancecar.finance_car_api.service.FinanciamentoService;

@RestController
@RequestMapping("/api/financiamentos")
public class FinanciamentoController {

    private final FinanciamentoService service;

    public FinanciamentoController(FinanciamentoService service) {
        this.service = service;
    }

    // --- CRUD ---
    @PostMapping
    public Financiamento criar(@RequestBody Financiamento financiamento) {
        return service.salvar(financiamento);
    }

    @GetMapping
    public List<Financiamento> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Financiamento> buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Financiamento atualizar(@PathVariable Long id, @RequestBody Financiamento financiamentoAtualizado) {
        financiamentoAtualizado.setId(id);
        return service.salvar(financiamentoAtualizado);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    // --- Simulação mantida ---
    @PostMapping("/simular")
    public Financiamento simular(@RequestBody FinanciamentoRequest request) {
        return service.calcularFinanciamento(
            request.getCliente(), 
            request.getVeiculo(),
            request.getParcelas(),
            request.getTaxaJuros()
        );
    }

    public static class FinanciamentoRequest {
        private Cliente cliente;
        private Veiculo veiculo;
        private int parcelas;
        private double taxaJuros;

        public Cliente getCliente() { 
        	return cliente; 
        	 }
        public void setCliente(Cliente cliente) { 
        	this.cliente = cliente; 
        }
        public Veiculo getVeiculo() {
        	return veiculo; 
        }
        
        public void setVeiculo(Veiculo veiculo) { 
        	this.veiculo = veiculo; 
        }
        public int getParcelas() {
        	return parcelas;
        }
        public void setParcelas(int parcelas) {
        	this.parcelas = parcelas;
        }
        public double getTaxaJuros() { 
        	return taxaJuros; 
        }
        public void setTaxaJuros(double taxaJuros) { 
        	this.taxaJuros = taxaJuros;
        }
    }
}
