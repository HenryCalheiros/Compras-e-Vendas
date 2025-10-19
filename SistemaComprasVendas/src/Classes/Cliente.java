package Classes;

public class Cliente {
    private int codigo;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String numero;
    private String bairro;
    private String cidade;
    private String uf;
    
        @Override
        public String toString() {
          return this.getNome();
        }
        public int getCodigo(){
            return codigo;
        }
        
        public String getNome(){
            return nome;
        }
        
        public String getCpf(){
            return cpf;
        }
        
        public String getEmail(){
            return email;
        }
        
        public String getTelefone(){
            return telefone;
        }
        
        public String getNumero(){
            return numero;
        }
        
        public String getBairro(){
            return bairro;
        }
        
        public String getCidade(){
            return cidade;
        }
        
        public String getUf(){
            return uf;
        }
        

        public void setCodigo(int codigo){
            this.codigo = codigo;
        }
        
        public void setNome(String nome){
            this.nome = nome;
        }
        
        public void setCpf(String cpf){
            this.cpf = cpf;
        }
        
        public void setEmail(String email){
            this.email = email;
        }
        
        public void setTelefone(String telefone){
            this.telefone = telefone;
        }
        
        public void setNumero(String numero){
            this.numero = numero;
        }
        
        public void setBairro(String bairro){
            this.bairro = bairro;
        }
        
        public void setCidade(String cidade){
            this.cidade = cidade;
        }
        
        public void setUf (String uf){
            this.uf = uf;
        }

        
}
