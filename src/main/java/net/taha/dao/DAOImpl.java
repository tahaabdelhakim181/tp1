package net.taha.dao;

public class DAOImpl implements IDAO {

    @Override
    public double getData() {
        System.out.println("Version base de données: récupération de la température");
        // Simulate database fetch
        return 25.0;
    }
}
