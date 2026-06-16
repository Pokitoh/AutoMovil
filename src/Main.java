public class Main {
    public static void main(String[] args) {

        // Crear instancia de AutoMovil
        AutoMovil auto = new AutoMovil();

        auto.setMarca("Toyota");
        auto.setModelo("Corolla");
        auto.setAño(2022);
        auto.setColor("Rojo Vino");

        System.out.println("Marca: " + auto.getMarca());
        auto.encender();
        auto.colocarMarcha();
        auto.acelerar();
        auto.apagar();
        auto.frenar();

        System.out.println("\n----- Honda Civic ------");

        //Crea instancia de HondaCivic

        HondaCivic honda = new HondaCivic();

        honda.setMarca("Honda");
        honda.setModelo("Civic");
        honda.setAño(2023);
        honda.setColor("Banco con negro");


        System.out.println("Mara: " + honda.getMarca());

        honda.encender();
        honda.colocarMarcha();
        honda.acelerar();
        honda.frenar();
        honda.apagar();



    }
}