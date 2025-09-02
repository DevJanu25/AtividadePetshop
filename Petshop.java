    /*Crie uma classe principal PetShop que contenha uma lista de objetos Animal.
    ○ O polimorfismo será demonstrado ao iterar por essa lista e chamar o método
    emitirSom() ou alimentar() para cada animal. O código chamador não
    precisa saber se o animal é um cachorro ou um gato, apenas que ele é um Animal e
    pode realizar a ação.*/


import java.util.ArrayList;
import java.util.List;  
public class Petshop {
    private List<Animal> animais;

    public Petshop(){
        this.animais = new ArrayList<>();
    }

    public void adicionarAnimal(Animal animal) {
        animais.add(animal);
    }

    public void listarAnimais() {
        for (Animal animal : animais) {
            System.out.println("Animal: " + animal.getNome());
            animal.emitirSom();
            animal.alimentar();
            System.out.println("-----------------");
        }
   }
}