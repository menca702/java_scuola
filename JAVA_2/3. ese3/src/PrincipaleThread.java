public class PrincipaleThread {

    public static void main(String[] args) throws InterruptedException  {

        //nome significativo - in base allo scopo del thread
        Calcolo c1 = new Calcolo("Thread somma", "somma", 100);
        Calcolo c2 = new Calcolo("Thread prodotto", "prodotto", 10);

        //per farli partire
        c1.start();
        c2.start();

        c1.join();
        c2.join();    

    }
}

/*
Dato che la join() attende la completa esecuzione dei thread,
il risultato della somma e del prodotto viene stampato solo dopo che entrambi i thread hanno terminato la loro esecuzione.
*/