package main;

public class JatekIndito {

    public static void main(String[] args) {
        Jatek csigaJatek = new CsigaVersenyJatek();
        Jatek kitalalosJatek = new KitalalosJatek();

        Jatek[] jatekok = {csigaJatek, kitalalosJatek, new Jatek()};
        for (Jatek jatek : jatekok) {
            System.out.println("csak obj " + jatek);
            System.out.println("toString: " + jatek.toString());

            jatek.kezdes(); // csak ez elérhető 

            if (jatek instanceof CsigaVersenyJatek) {
                CsigaVersenyJatek csv = (CsigaVersenyJatek) jatek;
                csv.indit();
            } else if (jatek instanceof KitalalosJatek) {
                KitalalosJatek kj = (KitalalosJatek) jatek;
                kj.start();
            }
        }
    }

}
