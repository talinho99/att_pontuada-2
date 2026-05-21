package com.example.att_pontuada2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class FuncionarioRequestDTO {

    @NotBlank (message = "O nome é obrigatório.")
    private String nome;

    @NotBlank(message = "O CPF é obrigatório.")
    private String cpf;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Formato de e-mail inválido.")
    private String email;

    @NotBlank(message = "O telefone é obrigatório.")
    private String telefone;

    @NotBlank(message = "O setor é obrigatório.")
    private String setor;

    @NotNull(message = "O salário é obrigatório.")
    @Positive(message = "O salário deve ser maior que zero.")
    private double salario;

    public FuncionarioRequestDTO() {
    }

    public FuncionarioRequestDTO(String email, double salario, String setor, String telefone, String cpf, String nome) {
        this.email = email;
        this.salario = salario;
        this.setor = setor;
        this.telefone = telefone;
        this.cpf = cpf;
        this.nome = nome;
    }

    public @NotBlank(message = "O nome é obrigatório.") String getNome() {
        return nome;
    }

    public void setNome(@NotBlank(message = "O nome é obrigatório.") String nome) {
        this.nome = nome;
    }

    public @NotBlank(message = "O CPF é obrigatório.") String getCpf() {
        return cpf;
    }

    public void setCpf(@NotBlank(message = "O CPF é obrigatório.") String cpf) {
        this.cpf = cpf;
    }

    public @NotBlank(message = "O e-mail é obrigatório.") @Email(message = "Formato de e-mail inválido.") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "O e-mail é obrigatório.") @Email(message = "Formato de e-mail inválido.") String email) {
        this.email = email;
    }

    public @NotBlank(message = "O telefone é obrigatório.") String getTelefone() {
        return telefone;
    }

    public void setTelefone(@NotBlank(message = "O telefone é obrigatório.") String telefone) {
        this.telefone = telefone;
    }

    public @NotBlank(message = "O setor é obrigatório.") String getSetor() {
        return setor;
    }

    public void setSetor(@NotBlank(message = "O setor é obrigatório.") String setor) {
        this.setor = setor;
    }

    @NotNull(message = "O salário é obrigatório.")
    @Positive(message = "O salário deve ser maior que zero.")
    public double getSalario() {
        return salario;
    }

    public void setSalario(@NotNull(message = "O salário é obrigatório.") @Positive(message = "O salário deve ser maior que zero.") double salario) {
        this.salario = salario;
    }
}
