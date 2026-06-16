public class AutoMovil {

    private String marca;
    private String modelo;
    private  int año;
    private String color;

    public AutoMovil() {
        System.out.println("Contructor de AutoMovil");
    }

    // Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }


    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // ... mas getters y setters

    //metodos
    public void encender() {
        System.out.println("El automovil esta encendiendo... ");
    }

    public void colocarMarcha() {
        System.out.println("El automovil cambia de marcha...");
    }
    public void acelerar() {
        System.out.println("El automovil se vuelve hacia adelante...");
    }

    public void frenar() {
        System.out.println("El automovil se detiene...");
    }

    public void apagar() {
        System.out.println("El automovil se apaga...");
    }




}
