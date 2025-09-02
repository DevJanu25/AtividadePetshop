public class Passaro extends Animal {
 
    public Passaro(String nome) {
        super(nome);
       
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " diz: Piu Piu ");
    }

    @Override
    public void alimentar() {
        System.out.println(getNome() + " está comendo sementes.");
    }
    
}
