public class HondaCivic extends AutoMovil {

    public HondaCivic () {
        super(); // Llama al constructor del padre
        System.out.println("Constructor de HondaCivic");
    }

        @Override
           public void encender() {
            System.out.println("El Honda Civic esta encendiendo con arranque deportivo...");
        }

        @Override
           public  void colocarMarcha() {
            System.out.println("El Honda Civic cambio de marcha...");
        }

        @Override
           public  void acelerar() {
            System.out.println("El Honda civic va hacia adelante...");
        }

        @Override
            public void frenar() {
            System.out.println("El Honda Civic esta frenando...");
        }

        @Override
            public void apagar() {
            System.out.println("El Honda Civic se esta apagando...");


        }
    }


