import java.util.Scanner;
public class Main {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre:");
        String nombre = sc.nextLine();
        System.out.println("Ingrese horas trabajadas:");
        int horas = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el costo por hora:");
        double precio = sc.nextDouble();
        sc.nextLine();

        EmpleadosHoras empleado1 = new EmpleadosHoras(nombre,horas,precio);
        empleado1.mostrarDatos();
        empleado1.setHorasTrabajadas(6);
        empleado1.mostrarDatos();
    }
}