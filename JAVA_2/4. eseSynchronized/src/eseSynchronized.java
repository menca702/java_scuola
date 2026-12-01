public class eseSynchronized {
    public static void main(String[] args) throws Exception {
        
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
Con synchronized su incrementa() e getValore() 
solo un thread alla volta può modificare il contatore, 
quindi nessun incremento viene perso.
Il risultato è sempre 40000, a ogni esecuzione.
*/
