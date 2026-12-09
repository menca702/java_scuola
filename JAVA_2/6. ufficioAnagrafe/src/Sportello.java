public class Sportello {
    
    static final int secondi = 3;

    public Sportello() {
    }

    public synchronized void cosegnaModulo (String nome, int secondi) {

        System.out.println("Buongiorno " + nome);
        System.out.println("Impiegato: prego compili il modulo " + nome);
        System.out.println("Richiedente " + nome + ": OK lo compilo subito ma...");
        System.out.println("...mi servono " + secondi + " secondi...");

        try {
                Thread.sleep(secondi * 1000);
        } catch (InterruptedException e) {
            //Thread.currentThread().interrupt();
            //System.err.println(nome + " interrotto ...");
            System.out.println(nome + " interrotto ...");
            return;
        }
    }

    public synchronized void stampa (String nome) {

        System.out.println("Impiegato " + nome + ": stampo la tua carta d'identità...");

        try {
                Thread.sleep(secondi * 1000);
        } catch (InterruptedException e) {
            //Thread.currentThread().interrupt();
            //System.err.println(nome + " interrotto ...");
            System.out.println(nome + " interrotto ...");
            return;
        }

        System.out.println("Impiegato " + nome + ": ecco la tua carta d'identità!\"");
    }
}