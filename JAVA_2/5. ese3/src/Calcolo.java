public class Calcolo extends Thread {

    String nome, operazione;
    int n;
    double risultato;

    public Calcolo(String nome, String operazione, int n) {
        this.nome = nome;
        this.operazione = operazione;
        this.n = n;
    }

    public void run() {

       if (operazione.equals("somma")) {
            int somma = 0;
            for (int i = 1; i <= n; i++) {
                somma += i;
            }
            System.out.println(nome + " - La somma dei numeri da 1 a " + n + " è: " + somma);

        } else if (operazione.equals("prodotto")) {
            int prodotto = 1;
            for (int i = 1; i <= n; i++) {
                prodotto *= i;
            }
            System.out.println(nome + " - Il prodotto dei numeri da 1 a " + n + " è: " + prodotto);
            
        } else {
            System.out.println(nome + " - Operazione non valida.");
        }

    }

    public double getRisultato() {
        return risultato;
    }
}