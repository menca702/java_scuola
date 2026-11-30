package PrimoEsempioSynchronized;

public class Contatore extends Thread{
    
    private int valore = 0;

    //synchronized fa accedere solo ad uno dei 2 metodi
    //o accede la scritturaa
    //o accede la lettura
    //se ce ne fosse stato un terzo, 
    
    public synchronized void incrementa() {
        valore++;
    }

    public synchronized int getValore() {
        return valore;
    }
}
