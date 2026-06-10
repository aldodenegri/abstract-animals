package org.lessons.java.abstract_animals;

public class Delfino extends Animale implements INuotante {

    @Override
    public void verso() {
        System.out.println("Fiu Fiu");
    }

    @Override
    public void nuota() {
        System.out.println("Sto nuotando!");
    }

    @Override
    public void mangia() {
        System.out.println("Il delfino mangia pesce");
    }

}
