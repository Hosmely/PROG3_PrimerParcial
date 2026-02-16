import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Tienda {
    
public static void main(String[] args){
        List<Producto> inventario = new ArrayList<>();
        Producto p1 = new ProductoElectronico("Laptop", 40000, 5, 15);
        Producto p2 = new ProductoElectronico("Mouse", 1200, 10, 6);
        Producto p3 = new ProductoElectronico("Teclado", 2500, 10, 8);
        Producto p4;
        Producto p5;

        try{
        p4 = new ProductoAlimento("Pan", 20, 60,"16/02/2026");
        p5 = new ProductoAlimento("Pan", 20, 60,"16/02/2026");
        inventario.add(p4);
        inventario.add(p5);
        }catch(ParseException pe){
            System.out.println(pe.getMessage());
        }
        Carrito carrito = new Carrito();
        
        inventario.add(p1);
        inventario.add(p2);
        inventario.add(p3);
        Scanner scan = new Scanner(System.in);
        int opcion;
        do{
            
            

            System.out.println("\t=====MENU TIENDA=====");
            System.out.println("1. Mostrar productos disponibles");
            System.out.println("2. Agregar producto al carrito");
            System.out.println("3. Ver carrito y total");
            System.out.println("4. Finalizar compra");
            System.out.println("0. Salir");
            System.out.print("\nOpcion: ");
            opcion = scan.nextInt();
            scan.nextLine();

            switch(opcion){
                case 1:
                    System.out.println("\t\t====Productos disponibles=====\n");
                    for (Producto producto : inventario) {
                        System.out.println(producto.ObtenerInformacion());
                    }
                    break;    
                case 2:
                    
                    try{
                        carrito.agregarProducto(p1, 1);
                        carrito.agregarProducto(p2, 1);
                        carrito.agregarProducto(p3, 1);
                        System.out.println("Productos Agregados!\n");
                    }catch(StockInsuficienteException sie){
                        System.out.println(sie.getMessage());
                    }
                    break;
                
                case 3:
                    carrito.mostrarCarrito();
                    carrito.calcularTotal();
                    break;
                case 4:
                    carrito.mostrarCarrito();
                    carrito.calcularTotal();
                    System.out.println("\nCompra finalizada!");
                case 0:
                    break;
                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
                    break;
            }

        }while(opcion !=0);

        scan.close();
}
}
