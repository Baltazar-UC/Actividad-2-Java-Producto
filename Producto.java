// Clase que representa un producto de una tienda.
// Almacena información como nombre, tamaño, precio y cantidad disponible.
public class Producto {
    // Nombre del producto
    String name;

    // Tamaño o presentación del producto
    String size;

    // Cantidad disponible en inventario
    int stock;

    // Precio del producto
    float price;

    // Constructor que inicializa todos los datos del producto
    public Producto(String nam, String siz, int sto, float pri){
        name = nam;
        size = siz;
        stock = sto;
        price = pri;
    }

    // Muestra en pantalla la información completa del producto
    void mostrarProducto(){
        System.out.printf("Nombre: %s | Tamaño: %s | Precio: $%.2f pesos | Cantidad: %d",name ,size ,price ,stock);
        System.out.println();

    }

    // Método principal donde se crean y prueban varios objetos Producto
    public static void main(String[] args){
        //Creacion de cada objeto y atributos propios
        System.out.println("*** Creación de Clase y Objetos Producto ***");

        // Creación del primer producto
        var producto1 = new Producto("Coca-Cola", "1 Litro", 15, 25);
        producto1.mostrarProducto();

        // Creación del segundo producto
        var producto2 = new Producto("Agua Ciel", "500ml", 10, 15);
        producto2.mostrarProducto();

        // Creación del tercer Producto
        var producto3 = new Producto("Pepsi", "600ml", 25, 22);
        producto3.mostrarProducto();

    }

}
