public class Persona extends Thread {

    String nome;
    Telescopio telescopio = new Telescopio();

    public Persona(String nome, Telescopio telescopio) {
        this.nome = nome;
        this.telescopio = telescopio;
    }

    public synchronized void run() {
        
        System.out.println(nome + " in attesa ...");
        telescopio.osserva(nome);

    }
}
