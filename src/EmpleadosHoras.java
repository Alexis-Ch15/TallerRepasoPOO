public class EmpleadosHoras extends Empleado {
    private double PagoHora;

    public EmpleadosHoras(String nombre, int horasTrabajadas, double PagoHora) {
        super(nombre,horasTrabajadas);
        this.PagoHora = PagoHora;
    }
     public double calcularSalario(){
        return PagoHora * getHorasTrabajadas();
     }
}
