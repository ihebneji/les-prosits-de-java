package tn.esprit.gestionzoo.entities;

public class Animal {
    protected String family;
    protected String name;
    protected int age;
    protected boolean mammal;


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
            System.out.println("Lanimal maynjmch yekhedh age negatif !");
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


    @Override
    public String toString() {
        return name + " (" + family + "), " + age + " ans" +
                (mammal ? " Mammifire" : " Non Mammifire");
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Animal)) return false;
        Animal a = (Animal) o;
        return age == a.age &&
                mammal == a.mammal &&
                name.equals(a.name) &&
                family.equals(a.family);
    }
}
