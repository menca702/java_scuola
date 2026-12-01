public class PrincipaleThread {

    public static void main(String[] args) throws InterruptedException {

        //nome significativo - in base allo scopo del thread
        Contatore c1 = new Contatore("Contatore 1", 20, 100);
        Contatore c2 = new Contatore("Contatore 2", 50,50);

        //per farli partire
        c1.start();
        c2.start();

    }
}

/*
Le esecuzione cambiano tra loro perchè i thread sono indipendenti 
e l'ordine in cui le righe vengono eseguite può cambiare perchè vengono eseguiti in parallelo
ed è lo scheduler a decidere quale thread eseguire.
*/