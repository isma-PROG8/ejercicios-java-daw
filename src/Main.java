//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GestorProductos gestor = new GestorProductos();
        gestor.agregarProducto(new Producto (12,"Mayonesa",3.20));
        gestor.agregarProducto(new Producto(516,"Avecrem",5.69));
        gestor.agregarProducto(new Producto(110,"Chocolate",2.15));

        //mostrar productos
        System.out.println("Lista de productos:");
        gestor.listarProductos().forEach(System.out::println);


        //buscar por id
        Producto encontrado = gestor.buscarPorId(516);
        System.out.println("con ese id es : " +encontrado);

        //eliminar producto por id
        gestor.eliminarProducto(12);

        //volver a mostrar lista
        System.out.println("Despues de eliminar  : ");
        gestor.listarProductos().forEach(System.out::println);

        //filtrar productos mas caros
       System.out.println( "los mas caros : ");
       List<Producto> productos = gestor.productosCaros(2.0);
       productos.forEach(System.out::println);

       // buscar por nombre
        System.out.println("Buscar producto llamado 'Avecrem':");
        gestor.buscarPorNombre("Avecrem").forEach(System.out::println);






    }
    }