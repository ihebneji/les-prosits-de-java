package tn.esprit.gestionzoo.entities;

public final class Terrestrial extends Animal {
    protected int nbrLegs;

    public Terrestrial(String family, String name, int age, boolean mammal, int nbrLegs) {
        super(family, name, age, mammal);
        this.nbrLegs = nbrLegs;
    }

    public int getNbrLegs() {
        return nbrLegs;
    }

    public void setNbrLegs(int nbrLegs) {
        this.nbrLegs = nbrLegs;
    }

    @Override
    public String toString() {
        return name + " (" + family + "), " + age + " ans"
                + (mammal ? " Mammifere" : " mch Mammifere")
                + ", nb pattes = " + nbrLegs;
    }
}
