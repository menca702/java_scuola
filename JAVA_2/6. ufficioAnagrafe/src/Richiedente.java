public class Richiedente extends Thread {
    
    String nome;
    Sportello sportello;

    public Richiedente(String nome, Sportello sportello) {
        this.nome = nome;
        this.sportello = sportello;
    }

    public synchronized void run() {
        
        int secondi = 5 + (int) (Math.random() * 6); // da 5 a 10 secondi

        sportello.cosegnaModulo(nome, secondi);

        try {
            Thread.sleep(secondi * 1000);
        } catch (InterruptedException e) {
            //Thread.currentThread().interrupt();
            //System.err.println(nome + " interrotto ...");
            System.out.println(nome + " interrotto ...");
            return;
        }

        System.out.println("Richiedente " + nome + ": Ho finito il modulo, vorrei la carta d'identità");

        sportello.stampa(nome);
    }
}