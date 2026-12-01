public class eseRaceCondition {
    public static void main(String[] args) throws InterruptedException  {
        
        Contatore count = new Contatore();
        Incrementatore[] threads = new Incrementatore[4];

        for (int i = 0; i < 4; i++) {
            threads[i] = new Incrementatore(count, 10000);
            threads[i].start();
        }

        for (int i = 0; i < 4; i++) {
            threads[i].join();
        }

        System.out.println("Valore finale: " + count.getValore());
    }
}

/*
Il risultato è sempre diverso perchè i thread sono indipendenti 
(con pochi incrementi è possibile che il risultato sia sempre lo stesso, ma con molti incrementi il risultato sarà sempre diverso)
e l'ordine in cui le righe vengono eseguite può cambiare perchè vengono eseguiti in parallelo
ed è lo scheduler a decidere quale thread eseguire.
inoltre l'incremento è un'operazione non atomica, 
quindi può succedere che due thread leggano lo stesso valore e lo incrementino, 
ed uno dei due perderà il proprio incremento.
*/