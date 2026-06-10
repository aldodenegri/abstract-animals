package org.lessons.java.abstract_animals;

public class Aquila extends Animale implements IVolante {

    @Override
    public void verso() {
        System.out.println("Craa");
    }

    @Override
    public void vola() {
        System.out.println("Sto volando!");
    }

    @Override
    public void mangia() {
        System.out.println("L'aquila mangia carne");
    }

}
