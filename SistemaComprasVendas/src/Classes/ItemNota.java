package Classes;

public class ItemNota {
    private int codigo;
    private int quantidade;
    private Produto procodigo;
    private Nota notcodigo;
    private String pronome;
    private int notacodigo;
    
        public int getCodigo(){
            return codigo;
        }

        public int getQuantidade(){
            return quantidade;
        }

        public Produto getProCodigo(){
            return procodigo;
        }
        
        public Nota getNotCodigo(){
            return notcodigo;
        }
        
        public String getProNome(){
            return pronome;
        }
        
        public int getNotaCodigo(){
            return notacodigo;
        }
    
        public void setCodigo(int codigo){
            this.codigo = codigo;
        }
        
        public void setQuantidade(int quantidade){
            this.quantidade = quantidade;
        }
        
        public void setProCodigo(Produto procodigo){
            this.procodigo = procodigo;
        }
        
        public void setNotCodigo(Nota notcodigo){
            this.notcodigo = notcodigo;
        }
        
        public void setProNome(String pronome){
            this.pronome = pronome;
        }
        
        public void setNotaCodigo(int notacodigo){
            this.notacodigo = notacodigo;
        }
}
