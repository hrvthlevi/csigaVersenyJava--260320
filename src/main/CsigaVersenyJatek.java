package main;

public class CsigaVersenyJatek extends Jatek {

    @Override
    public void kezdes() {
        //System.out.println("CsigaVersenyJatek -->indit()");
        super.kezdes();
        
    }
    public void indit(){
        System.out.println("CsigaVersenyJatek -->indit()");
        System.out.println("Csigák inicializálása");
    }
}
