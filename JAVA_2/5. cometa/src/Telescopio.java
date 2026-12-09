public class Telescopio {

    static final int secondi = 3;

    public synchronized void osserva(String nome) {

        System.out.println(nome + " in attesa ...");

        synchronized (this) { //synchronizede (lock) {codice eseguito da un solo thread} 
            
            System.out.println(nome + " ecco il mio turno ...");
            
            try {
                Thread.sleep(secondi * 1000);
            } catch (InterruptedException e) {
                //Thread.currentThread().interrupt();
                //System.err.println(nome + " interrotto ...");
                System.out.println(nome + " interrotto ...");
                return;
            }
        }

        System.out.println(nome + " finito");

    }
}