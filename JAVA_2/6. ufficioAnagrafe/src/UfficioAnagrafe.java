public class UfficioAnagrafe {
    public static void main(String[] args) throws Exception {
        
        Sportello t = new Sportello(); 
        
        String[] nomi = {"Ciro", "Salvatore", "Cosimo", "Mario", "Chicco",
                         "Luca", "Maria", "Miriam", "Marta", "Giovanni"};

        for (int i = 0; i < nomi.length; i++) {
            new Richiedente(nomi[i], s).start(); //costruttore.start
        }


    }
}
