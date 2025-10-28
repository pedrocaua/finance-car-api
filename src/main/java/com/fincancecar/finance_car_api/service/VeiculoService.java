package com.fincancecar.finance_car_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fincancecar.finance_car_api.model.Veiculo;
import com.fincancecar.finance_car_api.repository.VeiculoRepository;

@Service
public class VeiculoService {

    private final VeiculoRepository repo;

    public VeiculoService(VeiculoRepository repo) {
        this.repo = repo;
    }

    public Veiculo salvar(Veiculo veiculo) {
        return repo.save(veiculo);
    }

    public List<Veiculo> listarTodos() {
        return repo.findAll();
    }

    public Optional<Veiculo> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }
}
