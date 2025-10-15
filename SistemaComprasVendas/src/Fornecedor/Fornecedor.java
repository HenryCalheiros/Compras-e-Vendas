/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Fornecedor;

/**
 *
 * @author Henry
 */
public class Fornecedor {
    private int codigo;
    private String cnpj;
    private String nome;
    private String nomeFantasia;
    private String email;
    private String telefone;
    private int end_codigo;

    public Fornecedor(String cnpj, String nome, String nomeFantasia, String email, String telefone, int end_codigo) {
        this.cnpj = cnpj;
        this.nome = nome;
        this.nomeFantasia = nomeFantasia;
        this.email = email;
        this.telefone = telefone;
        this.end_codigo = end_codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getEnd_codigo() {
        return end_codigo;
    }

    public void setEnd_codigo(int end_codigo) {
        this.end_codigo = end_codigo;
    }
    
    
    
    
    
    
}
