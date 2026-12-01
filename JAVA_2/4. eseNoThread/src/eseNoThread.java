public class eseNoThread {
    
    public static void main(String[] args) throws InterruptedException  {
        
        Contatore count = new Contatore();
        Incrementatore inc = new Incrementatore(count, 40000);

        inc.run();

        System.out.println("Valore contatore: " + count.getValore());
    }
}

/*
senza thread, quindi un solo thread che esegue l'operazione, il risultato rimane invariato
*/