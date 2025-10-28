package com.fincancecar.finance_car_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fincancecar.finance_car_api.model.Cliente;
import com.fincancecar.finance_car_api.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public Cliente salvar(Cliente cliente) {
        return repo.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return repo.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }
}
