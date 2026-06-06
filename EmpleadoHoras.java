public class EmpleadoHoras extends Empleado {
    int horasTrabajadas;
    float valorHora;


    
    public EmpleadoHoras(String nombre, int id, int horasTrabajadas, float valorHora) {
        super(nombre, id);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }



    public float calcularSalario(){

        return horasTrabajadas*valorHora;
    }
}
