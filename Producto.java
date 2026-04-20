import java.util.Scanner;
public class Producto {
    String nombreProducto;
    double precio;
    int cantidad;
    // CONSTRUCTOR VACIO
    public Producto(){}

    void ingresarDatos(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa el nombre del equipo: ");
        nombreProducto = sc.nextLine();
        System.out.println("Ingrese el precio: ");
        precio = sc.nextFloat();
        System.out.println("Ingrese la cantidad a llevar: ");
        cantidad = sc.nextInt();
        sc.close();
    }
    void mostrarFactura(){
        System.out.println("********FACTURA*******");
        System.out.println("Nombre del Producto: " + nombreProducto);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Cantidad: " + cantidad);
        double total=(precio*cantidad);
        if(total>1000){
            System.out.println("Obtienes un descuento de 10%");
            System.out.println("Tu valor a cancelar es: " + (total-(total*0.10)));
        }else{
            System.out.println("No aplica descuento");
            System.out.println("Tu valor a pagar es: " + total);
        }
    }
}
