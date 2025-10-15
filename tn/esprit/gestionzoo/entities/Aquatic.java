package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal {
    private String habitat;

    public Aquatic(String family, String name, int age, boolean mammal, String habitat) {
        super(family, name, age, mammal);
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }


        public abstract void swim(); // 👈



    @Override
    public String toString() {
        return name + " (" + family + "), " + age + " ans"
                + (mammal ? " Mammifere" : " mahouch mammifère")
                + " - habitat : " + habitat;
    }

    Aquatic[] aquaticAnimals =new Aquatic[10];

    public void addAquaticAnimal(Aquatic a){
        aquaticAnimals[0]=a;

    }
    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (obj instanceof Aquatic a) {
            return age == a.age && name.equals(a.name) && habitat.equals(a.habitat);
        }
        return false;
    }


}
