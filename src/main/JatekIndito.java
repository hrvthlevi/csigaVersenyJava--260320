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
        }
    }

}
