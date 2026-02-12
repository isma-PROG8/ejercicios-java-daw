import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GestorProductos {
    private List<Producto> productos=new ArrayList<>();
    private Map<Long,Producto> productosPorId=new HashMap<>();

    public void agregarProducto(Producto producto){
        productos.add(producto);
        productosPorId.put(producto.getId(), producto);
    }
    public Producto buscarPorId(long id){
        return productosPorId.get(id);
    }
    public void eliminarProducto(long id){
        Producto producto = productosPorId.remove(id);
        if(producto!=null){
            productos.remove(producto);
        }
    }
    public List<Producto> listarProductos(){
        return productos;
    }
    public List <Producto> productosCaros(double precioMinimo){
        return productos.stream()
                .filter (p-> p.getPrecio()> precioMinimo)
                .toList();
    }
    public List<Producto> buscarPorNombre(String nombre) {
        return productos.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());
    }



}
