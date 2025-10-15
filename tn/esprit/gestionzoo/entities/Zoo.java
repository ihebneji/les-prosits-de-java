package tn.esprit.gestionzoo.entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;
    private int animalCount;
    private final static int MAX_ANIMALS = 25;
    private Aquatic[] aquaticAnimals;
    private int nbraquatic;



    public Zoo(String name, String city) {
        setName(name);
        this.city = city;
        this.animals = new Animal[MAX_ANIMALS];
        this.nbrCages = MAX_ANIMALS;
        this.animalCount = 0;
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Le zoo est plein. Impossible dajouter " + animal.getName());
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("Cet animal existe déjà : " + animal.getName());
            return false;
        }
        animals[animalCount] = animal;
        animalCount++;
        return true;
    }
    public void addAquaticAnimal(Aquatic a) {
        if (nbraquatic < 10) {
            aquaticAnimals[nbraquatic++] = a;
            System.out.println(a.getName() + " ajouté dans la section aquatique.");
        } else {
            System.out.println("Section aquatique pleine ! Impossible d’ajouter : " + a.getName());
        }
    }
    public void makeAquaticAnimalsSwim() {
        System.out.println("\n--- Tous les animaux aquatiques nagent ---");
        for (int i = 0; i < nbraquatic; i++) {
            aquaticAnimals[i].swim();
        }
    }
    public float maxPenguinSwimmingDepth() {
        float max = 0;
        for (int i = 0; i < nbraquatic; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                Penguin p = (Penguin) aquaticAnimals[i];
                if (p.getSwimmingDepth() > max) {
                    max = p.getSwimmingDepth();
                }
            }
        }
        return max;
    }

    public void displayNumberOfAquaticByType() {
        int dolphinCount = 0;
        int penguinCount = 0;

        for (int i = 0; i < nbraquatic; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) {
                dolphinCount++;
            } else if (aquaticAnimals[i] instanceof Penguin) {
                penguinCount++;
            }
        }

        System.out.println("\n--- Nombre d'animaux aquatiques par type ---");
        System.out.println("Dauphins : " + dolphinCount);
        System.out.println("Pingouins : " + penguinCount);
    }





    public void displayAnimals() {
        if (animalCount == 0) {
            System.out.println("Le zoo vide");
        } else {
            for (int i = 0; i < animalCount; i++) {
                System.out.println((i+1) + " - " + animals[i]);
            }
        }
    }




    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].equals(animal)) {
                return i;
            }
        }
        return -1;
    }

    public boolean isZooFull() {
        return animalCount >= MAX_ANIMALS;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            return false;
        }
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i+1];
        }
        animals[animalCount - 1] = null;
        animalCount--;
        return true;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.animalCount >= z2.animalCount) {
            return z1;
        } else {
            return z2;
        }
    }

    public void displayZoo() {
        System.out.println(this.toString());
    }

    public String toString() {
        return "Zoo " + name + " situé à " + city + " contient " + animalCount + " animaux.";
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.equals("")) {
            System.out.println("Le nom du zoo ne peux pas être vide");
            this.name = "ZooSansNom";
        } else {
            this.name = name;
        }
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getNbrCages() { return nbrCages; }
    public void setNbrCages(int nbrCages) { this.nbrCages = nbrCages; }

    public Animal[] getAnimals() { return animals; }
    public void setAnimals(Animal[] animals) { this.animals = animals; }

}
