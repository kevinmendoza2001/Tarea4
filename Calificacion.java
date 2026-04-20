import java.util.Scanner;
public class Calificacion {
    String nombre;
    double nota1;
    double nota2;
    double nota3;

    public Calificacion() {}

    double promedioFinal(){
        double promedio = ((nota1+nota2+nota3)/3);
        return promedio;
    }
    void estado(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa tu nombre: ");
        nombre = sc.nextLine();
        System.out.println("Ingresar nota 1: ");
        nota1 = sc.nextFloat();
        System.out.println("Ingresar nota 2: ");
        nota2 = sc.nextFloat();
        System.out.println("Ingresar nota 3: ");
        nota3 = sc.nextFloat();
        sc.close();
        System.out.println("Ingresa tu nombre: " + nombre);
        System.out.println("Ingresa tu nota1: " + nota1);
        System.out.println("Ingresa tu nota2: " + nota2);
        System.out.println("Ingresa tu nota3: " + nota3);
        if(promedioFinal()>=7){
            System.out.println("Tu nota final es: " + promedioFinal());
            System.out.println("Aprobaste esta asignatura!!!");
        }else{
            System.out.println("Tu nota final es: " + promedioFinal());
            System.out.println("Lo sentimos, reprobaste");
        }
    }
}
