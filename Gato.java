public  class Gato extends Animal {

    public Gato(String nome,String cor) {
        super(nome);
        this.setCor(cor);
       
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " Diz: Miau");
    }

    @Override
    public void alimentar() {
        System.out.println(getNome() + " está bebendo leite.");
    }
    
}
