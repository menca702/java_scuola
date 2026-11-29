package PrimoEsempioSynchronized;

public class Contatore extends Thread{
    
    private int valore = 0;

    // syncromisd fa accedere ad uno dei 2 metodi  o accedere alla scrittura o alla lettura, ma non a entrambi contemporaneamente. 
    // se ce ne fosse stato un terzo, ad esmpio il decremento, l'accesso è eslusivo tra 3 metodi e non 2

    public synchronized void incrementa() 
    {
        valore++;
    }

    public synchronized int getValore() 
    {
        return valore;
    }
}
