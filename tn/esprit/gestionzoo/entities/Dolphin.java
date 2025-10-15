package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatic {
    private float swimmingSpeed;


    public Dolphin() {
        super("Delphin", "Dauphin", 0, true, "océan");
        this.swimmingSpeed = 0.0f;
    }


    public Dolphin(String family, String name, int age, boolean mammal, String habitat, float swimmingSpeed) {
        super(family, name, age, mammal, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }


    @Override
    public void swim() {
        System.out.println(name + " le dauphin nage rapidement dans la " + getHabitat());
    }


    public float getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setSwimmingSpeed(float swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    @Override
    public String toString() {
        return name + " (" + family + "), " + age + " ans"
                + (mammal ? " Mammmifere" : " Non Mammifere")
                + " - habitat : " + getHabitat()
                + " - vitesse de nage : " + swimmingSpeed + " km/h";
    }
}
