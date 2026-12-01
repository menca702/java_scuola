public class Contatore {

    int valore = 0;

    public Contatore() {
    }
    
    public synchronized void incrementa() {
        valore++;
    }

    public synchronized int getValore() {
        return valore;
    }
}