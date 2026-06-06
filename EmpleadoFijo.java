public class EmpleadoFijo extends Empleado{
    
    float salarioBase;

    


    
    public EmpleadoFijo(String nombre, int id, float salarioBase) {
        super(nombre, id);
        this.salarioBase = salarioBase;
    }





    public float calcularSalario(){

        return salarioBase;
    }
}
