package PrimoEsempioSynchronized;

public class AvviaT {

    // Metodo principale Contenuto in AvviaT
    public static void main(String[] args) throws InterruptedException {
        
        Contatore c = new Contatore();

        // Creazione dei thread tramite la classe personalizzata
        Thread t1 = new ThreadIncrementa(c, 1000);
        Thread t2 = new ThreadIncrementa(c, 1000);

        // Avvio dei thread
        t1.start();
        t2.start();

        // Attesa del completamento dei thread
        t1.join();
        t2.join();

        // Risultato finale
        System.out.println("Valore finale del contatore: " + c.getValore());
    }
}