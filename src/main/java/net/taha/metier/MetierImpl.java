package net.taha.metier;

import net.taha.dao.IDAO;

public class MetierImpl implements IMetier {

    private IDAO dao; // weak coupling - depends on interface

    // Constructor injection
    public MetierImpl(IDAO dao) {
        this.dao = dao;
    }

    // Setter injection alternative

    @Override
    public double calcul() {
        // Call getData from DAO layer and perform calculation
        double data = dao.getData();
        System.out.println("Calculating with data: " + data);
        // example calculation
        return data * 2;
    }
}
