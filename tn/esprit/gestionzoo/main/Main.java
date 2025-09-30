package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class Main {
    public static void main(String[] args) {
        Animal lion = new Animal("Félin", "Lion", 5, true);
        Animal elephant = new Animal("Éléphantidés", "Éléphant", 12, true);
        Animal lion2 = new Animal("Félin", "Lion", 5, true);

        Zoo myZoo = new Zoo("Safari Park","Tounes");

        for (int i = 0; i < 27; i++) {
            myZoo.addAnimal(new Animal("TestFam", "Animal" + i, i, true));
        }

        System.out.println("\n--- Animaux du zoo ---");
        myZoo.displayAnimals();

        System.out.println("\n Recherche Lion : i = " + myZoo.searchAnimal(lion));
        System.out.println("Recherche Lion2 : i = " + myZoo.searchAnimal(lion2));

        System.out.println("\n Suppression Lion : " + myZoo.removeAnimal(lion));
        myZoo.displayAnimals();

        System.out.println("\n Zoo plein ? " + myZoo.isZooFull());

        Zoo zoo2 = new Zoo("Friguia", "Soussa");
        zoo2.addAnimal(elephant);
        Zoo plusGrand = Zoo.comparerZoo(myZoo, zoo2);
        System.out.println("\nZoo avec le plus d’animaux : " + plusGrand.getName());
    }
}
