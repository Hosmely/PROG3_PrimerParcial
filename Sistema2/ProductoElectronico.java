public class ProductoElectronico extends Producto {
private int mesesGarantia;

public ProductoElectronico(String nombre, double precio, int stock, int mesesGarantia){
    super(nombre, precio, stock);
    this.mesesGarantia = mesesGarantia;
}

public double calcularPrecioConGaratia(){    
    if(mesesGarantia >12)
        return getPrecio() +50;
    else 
        return getPrecio();
}
@Override
public String ObtenerInformacion(){
    return String.format("Producto: %s\tPrecio: $%s\tGarantia: %s meses ",getNombre(), getPrecio(), mesesGarantia);
}
}
