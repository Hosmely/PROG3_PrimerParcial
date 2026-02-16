import java.util.ArrayList;
import java.util.List;

public class Carrito {
    List<Producto> productos = new ArrayList<>();
    List<Integer> cantidades = new ArrayList<>();

    public void agregarProducto(Producto p, int cantidad)throws StockInsuficienteException{
        if(productos.size() > 5)
            System.out.println("Haz alcanzado la cantidad maxima de productos.");
        
        else if(cantidad > p.getStock())
            throw new StockInsuficienteException("La cantidad solicitada es mayor a la cantidad en stock.");
        else{
            productos.add(p);
            p.reducirStock(cantidad);
            cantidades.add(cantidad);
        }

    }

    public double calcularTotal(){
        double total = 0;
        int aux =0;
        for (Producto producto : productos) {
            total+= producto.getPrecio()* cantidades.get(aux++);
        }
        return total;
    }

    public void mostrarCarrito(){
        System.out.println("=====Carrito de compras=====");
        for (Producto producto : productos) {
            System.out.println(producto.ObtenerInformacion());
        }
    }
}
