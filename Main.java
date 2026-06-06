
public class Main {
    public static void main(String[] args) {
        Empleado empleados[] = {
                new EmpleadoFijo("Mauricio", 5687, 1800000),
                new EmpleadoComision("ciro", 24158, 1250000, 4, 3),
                new EmpleadoHoras("Fraynner", 1013556800, 14, 25000)
        };
        for (Empleado empleado : empleados) {
            empleado.mostrarInfo();
            System.out.println("Salario: " + empleado.calcularSalario());
            System.out.println("-------------");
        }
        Empleado empleadoMayor = empleados[0];
        for (Empleado empleado : empleados) {
            if(empleado.calcularSalario() > empleadoMayor.calcularSalario()){
                empleadoMayor = empleado;
            }
        }
        System.out.println("El empleado mejor pagado es " + empleadoMayor.nombre);
        System.out.println("Salario " + empleadoMayor.calcularSalario());
        
        

    }
}
