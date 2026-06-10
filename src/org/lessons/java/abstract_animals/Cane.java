package org.lessons.java.abstract_animals;

public class Cane extends Animale {

    @Override
    public void verso() {
        System.out.println("Bau");
    }

    @Override
    public void mangia() {
        System.out.println("Il cane mangia crocchette");
    }
    
}
