import java.util.ArrayList;
import java.util.List;
public class Empresa {
    public static void main(String[] args){
        List<Empleado> lista = new ArrayList<>();
        Empleado e1 = new EmpleadoTiempoCompleto("Jose Martinez", 3000, 500);
        Empleado e2 = new EmpleadoTiempoCompleto("Camilo Lopez", 3000, 500);
        Empleado e3 = new EmpleadoMedioTiempo("Jatnna Duarte", 200, 5);
        Empleado e4 = new EmpleadoMedioTiempo("Julian Duarte", 200, 5);
        lista.add(e1);
        lista.add(e2);
        lista.add(e3);
        lista.add(e4);


        System.out.println("\t====Listado de Empleados====");
        for (Empleado empleado : lista) {
            System.out.println(empleado.toString());
        }
        
        
        double suma = 0;
        for (Empleado empleado : lista) {
            suma+=empleado.calcularSalario();
        }
        System.out.println("\nLa suma de todos los salarios es: " +suma);


    }
}
