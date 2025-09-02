    abstract class Animal {
    private String nome;
    private String cor;

    public Animal(String nome) {
        this.nome = nome;
   }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;    
    }
    public void setCor(String cor) {
        this.cor = cor;
    }
    public abstract void emitirSom(); 
    public abstract void alimentar();
   
}   
