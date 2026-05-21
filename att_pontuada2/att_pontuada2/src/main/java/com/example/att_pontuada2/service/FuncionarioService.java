package com.example.att_pontuada2.service;

import com.example.att_pontuada2.dto.FuncionarioRequestDTO;
import com.example.att_pontuada2.dto.FuncionarioResponseDTO;
import com.example.att_pontuada2.model.FuncionarioModel;
import com.example.att_pontuada2.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FuncionarioService {
    @Autowired
    private FuncionarioRepository repository;

    public List<FuncionarioResponseDTO> listar() {
        return repository.findAll().stream().map(f ->
                new FuncionarioResponseDTO(f.getNome(), f.getEmail(), f.getTelefone(), f.getSetor(), f.getSalario())
        ).collect(Collectors.toList());
    }

    public void salvar(FuncionarioRequestDTO dto) {
        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("E-mail já cadastrado.");
        }
        if (repository.findByCpf(dto.getCpf()).isPresent()) {
            throw new RuntimeException("CPF já cadastrado.");
        }

        FuncionarioModel m = new FuncionarioModel();
        m.setNome(dto.getNome());
        m.setCpf(dto.getCpf());
        m.setEmail(dto.getEmail());
        m.setTelefone(dto.getTelefone());
        m.setSetor(dto.getSetor());
        m.setSalario(dto.getSalario());
        repository.save(m);
    }

    public void atualizar(Long id, FuncionarioRequestDTO dto) {
        FuncionarioModel m = repository.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado."));

        repository.findByEmail(dto.getEmail()).ifPresent(f -> {
            if (!f.getId().equals(id)) throw new RuntimeException("E-mail pertencente a outro funcionário.");
        });
        repository.findByCpf(dto.getCpf()).ifPresent(f -> {
            if (!f.getId().equals(id)) throw new RuntimeException("CPF pertencente a outro funcionário.");
        });

        m.setNome(dto.getNome());
        m.setCpf(dto.getCpf());
        m.setEmail(dto.getEmail());
        m.setTelefone(dto.getTelefone());
        m.setSetor(dto.getSetor());
        m.setSalario(dto.getSalario());
        repository.save(m);
    }

    public void deletar(Long id) {
        FuncionarioModel m = repository.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado."));
        repository.delete(m);
    }
}
