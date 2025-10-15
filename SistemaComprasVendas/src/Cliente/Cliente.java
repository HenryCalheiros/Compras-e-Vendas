package Cliente;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 2830482411035
 */
public class Cliente {
    private String cpf;
    private String nome;
    private String email;
    private String telefone;
    private int endCodigo;

    public Cliente(String Cpf,String nome, String email, String telefone, int endCodigo) {
        this.nome = nome;
        this.cpf = Cpf;
        this.email = email;
        this.telefone = telefone;
        this.endCodigo = endCodigo;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public int getEndCodigo() {
        return endCodigo;
    }

    public void setEndCodigo(int endCodigo) {
        this.endCodigo = endCodigo;
    }
    
}
