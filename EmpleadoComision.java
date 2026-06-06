public class EmpleadoComision extends Empleado {
    float salarioBase;
    float ventas;
    float comision;

    

    public EmpleadoComision(String nombre, int id, float salarioBase, float ventas, float comision) {
        super(nombre, id);
        this.salarioBase = salarioBase;
        this.ventas = ventas;
        this.comision = comision;
    }



    public float calcularSalario(){
        return salarioBase + (ventas * comision);
    }


}
