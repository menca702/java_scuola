public class cometa {
    public static void main(String[] args) throws Exception {

        Telescopio t = new Telescopio();
        
        Persona p1 = new Persona("Luca", t);
        Persona p2 = new Persona("Maria", t);
        Persona p3 = new Persona("Miriam", t);
        Persona p4 = new Persona("Marta", t);
        Persona p5 = new Persona("Giovanni", t);
        Persona p6 = new Persona("Francesco", t);
        Persona p7 = new Persona("Giulia", t);
        Persona p8 = new Persona("Alessandro", t);
        Persona p9 = new Persona("Federico", t);
        Persona p10 = new Persona("Chiara", t);

        p1.start();
        p2.start();
        p3.start();
        p4.start();
        p5.start();
        p6.start();
        p7.start();
        p8.start();
        p9.start();
        p10.start();
    }
}
