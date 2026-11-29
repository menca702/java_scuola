package PrimoEsempioSynchronized;

public class ThreadIncrementa extends Thread{

    private final Contatore contatore;
    private final int volte;

    public ThreadIncrementa(Contatore contatore, int volte) {
        this.contatore = contatore;
        this.volte = volte;
    }

    public void run() {
        for (int i = 0; i < volte; i++) {

            contatore.incrementa();
        }
    }
}