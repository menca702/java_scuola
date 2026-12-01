public class PrincipaleThread {

    public static void main(String[] args) throws InterruptedException {

        //nome significativo - in base allo scopo del thread
        PingPong c1 = new PingPong("Thread 1", 1000, "Ping", 10);
        PingPong c2 = new PingPong("Thread 2", 1000,"Pong", 10);

        //per farli partire
        c1.start();
        c2.start();

    }
}

/*
Le esecuzione non rispettando l'ordine di stampa perchè i thread sono indipendenti 
e l'ordine in cui le righe vengono eseguite può cambiare perchè vengono eseguiti in parallelo
ed è lo scheduler a decidere quale thread eseguire.
*/