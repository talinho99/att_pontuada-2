package com.example.att_pontuada2.service;

import com.example.att_pontuada2.dto.ClienteRequestDTO;
import com.example.att_pontuada2.dto.ClienteResponseDTO;
import com.example.att_pontuada2.model.ClienteModel;
import com.example.att_pontuada2.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {
    @Autowired

    private ClienteRepository repository;
    @Autowired private BCryptPasswordEncoder encoder;

    public List<ClienteResponseDTO> listar() {
        return repository.findAll().stream().map(c ->
                new ClienteResponseDTO(c.getNome(), c.getDataNascimento(), c.getEmail())
        ).collect(Collectors.toList());
    }

    public void salvar(ClienteRequestDTO dto) {
        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("E-mail já cadastrado.");
        }
        if (repository.findByCpf(dto.getCpf()).isPresent()) {
            throw new RuntimeException("CPF já cadastrado.");
        }

        ClienteModel m = new ClienteModel();
        m.setNome(dto.getNome());
        m.setCpf(dto.getCpf());
        m.setDataNascimento(dto.getDataNascimento());
        m.setEmail(dto.getEmail());
        m.setSenha(encoder.encode(dto.getSenha()));
        repository.save(m);
    }

    public void atualizar(Long id, ClienteRequestDTO dto) {
        ClienteModel m = repository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado."));

        repository.findByEmail(dto.getEmail()).ifPresent(c -> {
            if (!c.getId().equals(id)) throw new RuntimeException("Este e-mail já pertence a outro usuário.");
        });
        repository.findByCpf(dto.getCpf()).ifPresent(c -> {
            if (!c.getId().equals(id)) throw new RuntimeException("Este CPF já pertence a outro usuário.");
        });

        m.setNome(dto.getNome());
        m.setCpf(dto.getCpf());
        m.setDataNascimento(dto.getDataNascimento());
        m.setEmail(dto.getEmail());
        m.setSenha(encoder.encode(dto.getSenha()));
        repository.save(m);
    }

    public void deletar(Long id) {
        ClienteModel m = repository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado."));
        repository.delete(m);
    }


}
