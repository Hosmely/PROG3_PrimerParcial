public class EmpleadoMedioTiempo extends Empleado {
    private int horasTrabajadas;
    public EmpleadoMedioTiempo(String nombre, double salarioBase, int horasTrabajadas){
        super(nombre, salarioBase);
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario(){
        return getSalarioBase()*(double)horasTrabajadas;
    }

     public String toString(){
        return String.format("Nombre: %s\tSalario total: %s",getNombre(), calcularSalario());
    }

}
