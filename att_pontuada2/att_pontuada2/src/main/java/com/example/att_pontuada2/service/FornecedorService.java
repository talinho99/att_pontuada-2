package com.example.att_pontuada2.service;

import com.example.att_pontuada2.dto.FornecedorRequestDTO;
import com.example.att_pontuada2.dto.FornecedorResponseDTO;
import com.example.att_pontuada2.model.FornecedorModel;
import com.example.att_pontuada2.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository repository;

    public List<FornecedorResponseDTO> listar() {
        return repository.findAll().stream().map(f ->
                new FornecedorResponseDTO(f.getNome(), f.getEmail(), f.getTelefone())
        ).collect(Collectors.toList());
    }

    public void salvar(FornecedorRequestDTO dto) {
        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("E-mail já cadastrado.");
        }
        if (repository.findByCnpj(dto.getCnpj()).isPresent()) {
            throw new RuntimeException("CNPJ já cadastrado.");
        }

        FornecedorModel m = new FornecedorModel();
        m.setNome(dto.getNome());
        m.setCnpj(dto.getCnpj());
        m.setEmail(dto.getEmail());
        m.setTelefone(dto.getTelefone());
        repository.save(m);
    }

    public void atualizar(Long id, FornecedorRequestDTO dto) {
        FornecedorModel m = repository.findById(id).orElseThrow(() -> new RuntimeException("Fornecedor não encontrado."));

        repository.findByEmail(dto.getEmail()).ifPresent(f -> {
            if (!f.getId().equals(id)) throw new RuntimeException("E-mail pertencente a outro fornecedor.");
        });
        repository.findByCnpj(dto.getCnpj()).ifPresent(f -> {
            if (!f.getId().equals(id)) throw new RuntimeException("CNPJ pertencente a outro fornecedor.");
        });

        m.setNome(dto.getNome());
        m.setCnpj(dto.getCnpj());
        m.setEmail(dto.getEmail());
        m.setTelefone(dto.getTelefone());
        repository.save(m);
    }

    public void deletar(Long id) {
        FornecedorModel m = repository.findById(id).orElseThrow(() -> new RuntimeException("Fornecedor não encontrado."));
        repository.delete(m);
    }
}
