public class Empleado {
    private String nombre;
    private int horasTrabajadas;

    public String getNombre() {
        return nombre;
    }


    public Empleado(String nombre, int horasTrabajadas) {
        this.nombre = nombre;
        this.horasTrabajadas = horasTrabajadas;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double calcularSalario(){
        return  1;
    }
    public void mostrarDatos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Horas Trabajadas: " + horasTrabajadas);
        System.out.println("Salario: " + calcularSalario());
    }
}
