import java.util.Scanner;
public class Estudiante {
    String nombre;
    String carrera;
    int edad;
    /// Debemos crear un constructor vacío en donde se guarden los datos
    public Estudiante() {
    }
    /// Al registrar la variable para poder pedir datos por consola
    /// debemos indicar directamente el nombre de la variable, más no
    /// nuevamente su tipo de dato, ya que con esto crearimos uno
    /// nuevo y el algoritmo no sabría qué datos mostrar, procurando
    /// que tengamos un null en pantalla.
    void registrarDatos(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Por favor ingresa tu nombre: ");
        nombre = sc.nextLine();
        System.out.println("Por favor ingresa tu carrera: ");
        carrera = sc.nextLine();
        System.out.println("Por favor ingresa tu edad: ");
        edad = sc.nextInt();
        sc.close();
        /// Como buena práctica debemos cerrar el scanner
    }
    void mostrarDatos(){
        System.out.println("Informacion del estudiante");
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Edad: " + edad);
    }

}
