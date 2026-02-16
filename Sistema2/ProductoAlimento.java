import java.text.DateFormat;
import java.text.ParseException;

public class ProductoAlimento extends Producto {

private String fechaVencimiento;

public ProductoAlimento(String nombre, double precio, int stock, String fechaVencimiento)throws ParseException{
    super(nombre, precio, stock);
    DateFormat formato = DateFormat.getDateInstance(DateFormat.SHORT); // FORMATO DD/MM/YYYY
    formato.parse(fechaVencimiento);
    this.fechaVencimiento = fechaVencimiento;
}

public boolean estaProximoAVencer(){
    return fechaVencimiento.contains("02/2026") && fechaVencimiento.contains("03/2026");
}

@Override
public String ObtenerInformacion(){
    return String.format("Producto: %s\tPrecio: $%s\tFecha de vencimiento: %s ",getNombre(), getPrecio(), fechaVencimiento);
}


}


