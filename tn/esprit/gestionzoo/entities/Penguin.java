package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatic {
    protected float swimmingDepth;


    public Penguin() {
        super("Spheniscidae", "Pingouin", 0, false, "glace");
        this.swimmingDepth = 0;
    }


    public Penguin(String family, String name, int age, boolean mammal, String habitat, float swimmingDepth) {
        super(family, name, age, mammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }


    @Override
    public void swim() {
        System.out.println(name + " le pingouin plonge dans la " + getHabitat());
    }

    public float getSwimmingDepth() {
        return swimmingDepth;
    }

    public void setSwimmingDepth(float swimmingDepth) {
        this.swimmingDepth = swimmingDepth;
    }

    @Override
    public String toString() {
        return name + " (" + family + "), " + age + " ans"
                + (mammal ? " Mammifere" : " mch Mammifere")
                + " - habitat : " + getHabitat()
                + " - profondeur de nage : " + swimmingDepth + " m";
    }
}
