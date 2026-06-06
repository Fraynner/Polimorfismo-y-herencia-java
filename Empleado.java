public class Empleado {
    String nombre;
    int id;

    

    public Empleado(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }

    public float calcularSalario() {
        return 0;

    }

    public void mostrarInfo() {
        System.out.println("Nombre empleado: " + nombre);
        System.out.println("ID: " + id);
    }
}
