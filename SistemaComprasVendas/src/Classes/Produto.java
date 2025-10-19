package Classes;
public class Produto {
    private int codigo;
    private String nome;
    private String descricao;
    private float precoVenda;
    private int Estoque;
        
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

        public String getDescricao(){
            return descricao;
        }

        public float getPrecoVenda(){
            return precoVenda;
        }
    
        public int getEstoque(){
            return Estoque;
        }
   
        public void setCodigo(int codigo){
            this.codigo = codigo;
        }
        
        public void setNome(String nome){
            this.nome = nome;
        }
        
        public void setDescricao(String desc){
            this.descricao = desc;
        }
        
        public void setPrecoVenda(float precoVenda){
            this.precoVenda = precoVenda;
        }
        
        public void setEstoque(int Estoque){
            this.Estoque = Estoque;
        }
}
