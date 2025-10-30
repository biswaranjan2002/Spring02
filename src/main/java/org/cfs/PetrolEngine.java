package org.cfs;

public class PetrolEngine implements Engine{

    public PetrolEngine() {
        System.out.println("petrol eng constructor");
    }

    @Override
    public int start() {
        return 1;
    }
}
