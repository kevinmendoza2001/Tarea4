import java.util.Scanner;

public class Planilla {
    String nombreCliente;
    double consumo;

    public Planilla(){}

    double calculoPlanilla(){
        double calculoIVA = ((consumo*0.15));
        return calculoIVA;
    }
    void calculoTotal(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa tu nombre: ");
        nombreCliente = sc.nextLine();
        System.out.println("Ingrese su consumo mensual: ");
        consumo = sc.nextFloat();
        sc.close();
        System.out.println("******PLANILLA DE LUZ******");
        System.out.println("Su nombre: " + nombreCliente);
        System.out.println("Subtotal: " + consumo);
        System.out.println("IVA: " + calculoPlanilla());
        System.out.println("Total a pagar: " + (calculoPlanilla()+consumo));
    }
}
