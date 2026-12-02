public class Persona {

    String nome;
    static final int minuti = 3;
    boolean isWait, isRun = false;

    public Persona(String nome) {
        this.nome = nome;
    }

    public void run() {

        isRun = true;
        isWait = false;

        if (isWait) {
            try {
                System.out.println(nome + " in attesa ...");
                Thread.sleep(minuti * 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(nome + " interrotto ...");
                return;
            }
        }

    }
    
}
