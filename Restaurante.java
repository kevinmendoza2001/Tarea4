import java.util.Scanner;
public class Restaurante {
    String cliente;
    String plato;
    double precio;
    int cantidad;

    public Restaurante() {}

    void pedido (){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nombre del Cliente: ");
        cliente = sc.nextLine();
        System.out.println("Plato pedido: ");
        plato = sc.nextLine();
        System.out.println("Ingrese el valor: ");
        precio = sc.nextFloat();
        System.out.println("Ingrese la cantidad del pedido: ");
        cantidad = sc.nextInt();
        sc.close();
    }
    double calcularDescuento(){
        double descuento = 0.10;
        return descuento;
    }
    void calcularTotal(){
        System.out.println("Cliente: " + cliente);
        System.out.println("Plato: " + plato);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        double total=precio*cantidad;
        System.out.println("Subtotal: " + total);
        System.out.println("Descuento: " + (total*0.10));
        System.out.println("Total final: " + (total-(total*0.10)));
    }
}
