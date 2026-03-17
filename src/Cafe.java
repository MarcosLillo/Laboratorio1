public class Cafe {
    private String  nombre;
    private String tamano;
    private double precio;

    public Cafe(String nombre, String tamano, double precio) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;

    }

    public String getNombre() {
        return nombre;
    }

    public String getTamano() {
        return tamano;
    }

    public double getPrecio() {
        return precio;
    }

    public void MostrarTicket(){
        System.out.println("---TICKET CAFE---");
        System.out.println("Tipo de cafe: "+this.nombre);
        System.out.println("Tamaño: "+this.tamano);
        System.out.println("precio: "+this.precio);
    }
}
