package Classes;
public class Fornecedor {
    private int codigo;
    private String nome;
    private String nomeFantasia;
    private String cnpj;
    private String email;
    private String telefone;
    private String numero;
    private String bairro;
    private String municipio;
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
        
        public String getNomeFantasia(){
            return nomeFantasia;
        }
        
        public String getCnpj(){
            return cnpj;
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
        
        public String getMunicipio(){
            return municipio;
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
        
        public void setNomeFantasia(String nomeFantasia){
            this.nomeFantasia = nomeFantasia;
        }
        
        public void setCnpj(String cnpj){
            this.cnpj = cnpj;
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
        
        public void setMunicipio(String municipio){
            this.municipio = municipio;
        }
        
        public void setUf (String uf){
            this.uf = uf;
        }
}
