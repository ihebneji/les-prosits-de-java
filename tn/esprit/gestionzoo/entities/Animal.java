package tn.esprit.gestionzoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean mammal;


    public Animal(String family, String name, int age, boolean mammal) {
        this.family = family;
        this.name = name;
        setAge(age);
        this.mammal = mammal;
    }


    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("l animal ne peut pas avoir un âge négative ");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public boolean isMammal() {
        return mammal;
    }

    public void setMammal(boolean mammal) {
        this.mammal = mammal;
    }


    public String toString() {
        return name + " de la famille " + family + " | âge: " + age + " | mammifère: " + mammal;
    }


    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Animal)) return false;
        Animal a = (Animal) o;
        return this.name.equals(a.name) &&
                this.family.equals(a.family) &&
                this.age == a.age &&
                this.mammal == a.mammal;
    }
}
