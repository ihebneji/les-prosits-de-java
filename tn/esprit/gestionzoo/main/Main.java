package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class Main {
    public static void main(String[] args) {


        Aquatic aquatic1 = new Aquatic("hout", "Requin", 10, false, "océan") {
            @Override
            public void swim() {

            }
        };
        Terrestrial terrestrial1 = new Terrestrial("Félin", "Tigre", 7, true, 4);
        Dolphin dolphin1 = new Dolphin("Delphin", "Dauphin Bleu", 5, true, "mer", 25.5f);
        Penguin penguin1 = new Penguin("Spheniscida", "Pinguin Empereur", 3, false, "glaciere", 12.3f);

        System.out.println(" TEST  OBJETS (hedhoukom elli to string) ");
        System.out.println(aquatic1);
        System.out.println(terrestrial1);
        System.out.println(dolphin1);
        System.out.println(penguin1);


        System.out.println("\n test taa  METHODE swim() ");
        aquatic1.swim();
        dolphin1.swim();
        penguin1.swim();


        Zoo zoo = new Zoo("Zoo d Tunis", "Tunisiaa");
        zoo.addAnimal(aquatic1);
        zoo.addAnimal(terrestrial1);
        zoo.addAnimal(dolphin1);
        zoo.addAnimal(penguin1);

        System.out.println("\n affichage taa3 animaux ");
        zoo.displayAnimals();


        zoo.addAquaticAnimal(aquatic1);
        zoo.addAquaticAnimal(dolphin1);
        zoo.addAquaticAnimal(penguin1);

        System.out.println("\n affichage des animaux aquatiques ");
       /* zoo.displayAquaticAnimals();*/
        zoo.makeAquaticAnimalsSwim();
        System.out.println("\nProfondeur maximale des pingouins : " + zoo.maxPenguinSwimmingDepth() + " mètres");

        zoo.displayNumberOfAquaticByType();

        System.out.println("\nNb totale des animaux fl zoo : " + zoo.getAnimals());

    }
}
