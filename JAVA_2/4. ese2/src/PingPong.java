public class PingPong extends Thread {

    String nome, stampa;
    int wait, esecuzione;

    public PingPong(String n, int wait, String stampa, int esecuzione) {
        nome = n;
        this.wait = wait;
        this.stampa = stampa;
        this.esecuzione = esecuzione;
    }

    public void run() {

        for (int i = 1; i <= esecuzione; i++) {

            System.out.println(nome + ": ciclo " + i + "- " + stampa);
            
            try {
                Thread.sleep(wait);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(nome + " interrotto durante la pausa.");
                return;
            }
        }

    }
}