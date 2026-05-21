package com.example.att_pontuada2.controller;

import com.example.att_pontuada2.dto.FornecedorRequestDTO;
import com.example.att_pontuada2.dto.FornecedorResponseDTO;
import com.example.att_pontuada2.service.FornecedorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {
    @Autowired
    private FornecedorService service;

    @GetMapping
    public ResponseEntity<List<FornecedorResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> salvar(@Valid @RequestBody FornecedorRequestDTO dto) {
        service.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensagem", "Cadastrado com sucesso."));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizar(@PathVariable("id") Long id, @Valid @RequestBody FornecedorRequestDTO dto) {
        service.atualizar(id, dto);
        return ResponseEntity.ok(Map.of("mensagem", "Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletar(@PathVariable("id") Long id) {
        service.deletar(id);
        return ResponseEntity.ok(Map.of("mensagem", "Deletado com sucesso."));
    }

}
