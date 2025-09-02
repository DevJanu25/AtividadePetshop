public class Cachorro extends Animal {

    private String raca;
    private String cor;

    public  Cachorro(String nome, String raca,String cor) {
        super(nome);
        this.cor = cor;
        this.raca = raca;
        
    }
    
    @Override
    public void emitirSom() {
        System.out.println(getNome() + " Au Au");
    }

    @Override
    public void alimentar() {
        System.out.println(getNome() + " está comendo ração.");
    } 
    
}





