package org.lessons.java.abstract_animals;

public class Passerotto extends Animale implements IVolante {

    @Override
    public void verso() {
        System.out.println("Cip Cip");
    }

    @Override
    public void vola() {
        System.out.println("Sto volando!");
    }

    @Override
    public void mangia() {
        System.out.println("Il passerotto mangia semi");
    }

}
