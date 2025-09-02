public class Main {
    
    public static void main(String[] args) {


        Animal cachorro = new Cachorro("Luna", "Pitbull","Preto-branco");
        Animal gato = new Gato("Mingau","Branco");       
        Animal passaro = new Passaro(" Frajola ");
        Animal[] animais = {cachorro, gato, passaro};

        for (Animal animal : animais) {
            animal.emitirSom();
            animal.alimentar();
            System.out.println("-----------------");

        }        
        
       
    }
}
       