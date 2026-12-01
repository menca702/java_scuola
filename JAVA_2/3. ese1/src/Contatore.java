public class Contatore extends Thread {

    String nome;
    int a;
    int wait;

    public Contatore(String n, int a, int wait) {
        nome = n;
        this.a = a;
        this.wait = wait;
    }

    public void run() {

        // codice thread = output numero

        for (int i = 1; i <= a; i++) {

            System.out.println(nome + ": " + i);
            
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