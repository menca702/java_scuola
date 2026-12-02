public class Persona extends Thread {

    String nome;
    static final int minuti = 3;
    static final Object telescopio = new Object();

    public Persona(String nome) {
        this.nome = nome;
    }

    public synchronized void run() {

        
        System.out.println(nome + " in attesa ...");

        synchronized (telescopio) { //synchronizede (lock) {codice eseguito da un solo thread} 
            
            System.out.println(nome + " ecco il mio turno ...");
            
            try {
                Thread.sleep(minuti * 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(nome + " interrotto ...");
                return;
            }
        }

        System.out.println(nome + " finito");

    }
    
}
