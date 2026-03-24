package com.eb.gerenciamentodepartamentos.service;

import com.eb.gerenciamentodepartamentos.entity.Departamento;
import com.eb.gerenciamentodepartamentos.repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository departamentoRepository;

    public List<Departamento> listarTodos() {
        return departamentoRepository.findAll();
    }

    public Optional<Departamento> buscarPorId(Long id) {
        return departamentoRepository.findById(id);
    }

    public Departamento criar(Departamento departamento) {
        return departamentoRepository.save(departamento);
    }

    public void deletarPorId(Long id) {
        departamentoRepository.deleteById(id);
    }
}
