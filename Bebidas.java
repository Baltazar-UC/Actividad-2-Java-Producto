// Clase que representa una Bebida de una tienda.
// Almacena información como nombre, tamaño, precio y cantidad disponible.
public class Bebidas{
    // Nombre del producto
    String name;

    // Tamaño o presentación del producto
    String size;

    // Cantidad disponible en inventario
    int stock;

    // Precio del producto
    float price;

    // Constructor que inicializa todos los datos del producto
    public Bebidas(String name, String size, int stock, float price){
        this.name = name;
        this.size = size;
        this.stock = stock;
        this.price = price;
    }

    // Muestra en pantalla la información completa del producto
     protected void mostrarProducto(){
        System.out.printf("Nombre: %s | Tamaño: %s | Precio: $%.2f pesos | Cantidad: %d",name ,size ,price ,stock);
        System.out.println();
    }
}

// Implementación del concepto de herencia
// Se crea clase hija "Alcoholica" que hereda los atributos de la clase padre "Bebidas"
class Alcoholica extends Bebidas{
    float vol_alcohol;

    public Alcoholica(String name, String size, int stock, float price, float vol_alcohol){
        //Por medio de super() se traspasan los datos necesarios a la clase padre para la instaciacion de los objetos.
        super(name,size,stock,price);

        this.vol_alcohol = vol_alcohol;
    }

    //Es sobrescrito el método "mostrarProducto() de la clase padre modificando la estructura."
    @Override
    protected void mostrarProducto(){
        System.out.printf("Nombre: %s | Tamaño: %s | Precio: $%.2f pesos | Cantidad: %d | Vol.Alcohólicas: %.2f %%",name ,size ,price ,stock,vol_alcohol);
        System.out.println();
    }
}

// Se crea clase hija "NoAlcoholica" que hereda los atributos de la clase padre "Bebidas"
class NoAlcoholica extends Bebidas{
    String type;

    public NoAlcoholica(String name, String size, int stock, float price, String type){
        //Por medio de super() se traspasan los datos necesarios a la clase padre para la instaciacion de los objetos.
        super(name,size,stock,price);

        this.type = type;
    }

    //Es sobrescrito el método "mostrarProducto()" de la clase padre modificando la estructura.
    @Override
    protected void mostrarProducto(){
        System.out.printf("Nombre: %s | Tamaño: %s | Precio: $%.2f pesos | Cantidad: %d | Tipo: %s",name ,size ,price ,stock ,type);
        System.out.println();
    }
}

class CreacionObjetos{
    // Método principal donde se crean las bebidas como objetos
    public static void main(String[] args){
        //Creación de cada objeto y atributos propios
        System.out.println("*** Creación de Clase y Objetos Producto ***");

        //Se instancian dos objetos "Bebida" usando la clase NoAlcoholica.
        var bebida1 = new NoAlcoholica("Coca Cola","600ml",50,25,"Refresco");
        bebida1.mostrarProducto();

        var bebida2 = new NoAlcoholica("e-pura","500ml",60,20,"Agua");
        bebida2.mostrarProducto();

        //Se instancian dos objetos "Bebida" usando la clase Alcoholica.
        var bebida3 = new Alcoholica("Heineken","350ml",50,35,8);
        bebida3.mostrarProducto();

        var bebida4 = new Alcoholica("Tecate","1.2lt",10,80,4);
        bebida4.mostrarProducto();
    }
}
