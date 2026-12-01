public class Incrementatore extends Thread{
    
    Contatore contatore;
    int volte;

    public Incrementatore(Contatore contatore, int volte) {
        this.contatore = contatore;
        this.volte = volte;
    }

    public void run() {
        for (int i  = 0; i < volte; i++) {
            contatore.incrementa();
        }
    }
}
