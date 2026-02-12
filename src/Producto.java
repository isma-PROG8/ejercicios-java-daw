public class Producto {
    private long id;
    private String nombre;
    private double precio;
    public Producto(long id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
    public long getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    @Override
public String toString(){
        return "Producto " + id+ " se llama " + nombre+ " y cuesta " + precio;


}
}
