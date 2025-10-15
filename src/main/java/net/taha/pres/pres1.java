package net.taha.pres;

import net.taha.dao.IDAO;
import net.taha.dao.DAOImpl;
import net.taha.metier.MetierImpl;

 class MainAppStatic {

    public static void main(String[] args) {
        IDAO dao = new DAOImpl();
        MetierImpl metier = new MetierImpl(dao); // Inject DAO dependency
        double result = metier.calcul();
        System.out.println("Resultat: " + result);
    }
}
