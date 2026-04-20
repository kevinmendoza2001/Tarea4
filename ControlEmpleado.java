import java.util.Scanner;
public class ControlEmpleado {
    String nombre;
    int horasTrabajadas;
    int pagosHora= 4 ;
    double sueldo;

    public ControlEmpleado() {}

    double calculoBono(){
        double bono = 20;
        return bono;
    }

    void calculoSueldo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa tu nombre: ");
        nombre = sc.nextLine();
        System.out.println("Ingresa tus horas trabajadas: ");
        horasTrabajadas = sc.nextInt();
        System.out.println("Ingresa tu sueldo base: ");
        sueldo = sc.nextDouble();
        sc.close();
    }
    void sueldoFinal(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Sueldo base: " + sueldo);
        System.out.println("Bono: " + calculoBono());
        System.out.println("Sueldo final: " + ((horasTrabajadas*pagosHora)+(calculoBono()+sueldo)));
    }
}
