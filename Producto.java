// Clase abstracta que representa un producto dentro del sistema de inventario.
// Contiene los atributos y métodos comunes que compartirán todos los tipos de productos.
public abstract class Producto{
    // Atributos generales de cualquier producto.
    protected int id;
    protected String name;
    protected double price;
    protected int stock;

    // Constructor que inicializa los atributos comunes del producto.
    public Producto(int id, String name, double price, int stock){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Muestra la información general del producto.
    // Este método será reutilizado por las clases derivadas.
    protected void detallesProducto(){
        System.out.printf("\nID: %d | Nombre: %s | Precio: $%.2f pesos | Can.Inventario: %d",id , name, price, stock);
    }
}

// Clase derivada que representa productos perecederos.
// Hereda los atributos comunes de la clase Producto.
class Perecedero extends Producto{
    // Atributos exclusivos de los productos perecederos.
    String expiration;
    String storage;

    // Constructor que inicializa los atributos heredados mediante super()
    // y los atributos propios de la subclase.
    public Perecedero(int id, String name, double price, int stock, String expiration, String storage){
        super(id,name,price,stock);

        this.expiration = expiration;
        this.storage = storage;
    }

    // sobrescribe el método de la clase padre agregando
    // la información específica de un producto perecedero.
    @Override
    protected void detallesProducto(){
        super.detallesProducto();
        System.out.printf("| Caducidad: %s | Temp.Almacenaje: %s", expiration, storage);
    }
}

// Clase derivada que representa productos electrónicos.
// Hereda los atributos y métodos de la clase Producto.
class Electronico extends Producto{
    // Atributos propios de un producto electrónico.
    String serial;
    int warranty;

    // Constructor de la clase Electronico.
    public Electronico(int id, String name, double price, int stock, String serial, int warranty){
        super(id,name,price,stock);

        this.serial = serial;
        this.warranty = warranty;
    }

    // sobrescribe el método de la clase padre para mostrar
    // la información específica del producto electrónico.
    @Override
    public void detallesProducto(){
        super.detallesProducto();
        System.out.printf("| No.serie: %s | Garantía: %d Meses",serial ,warranty);
    }
}

// Clase derivada que representa productos de ropa y calzado.
// Hereda las características generales de la clase Producto.
class Ropa_Calzado extends Producto{
    // Atributos exclusivos de la categoría.
    String talla;
    String color;
    String material;

    // Constructor de la clase Ropa_Calzado.
    public Ropa_Calzado(int id, String name, double price, int stock, String talla, String color, String material){
        super(id, name, price,stock);

        this.talla = talla;
        this.color = color;
        this.material = material;
    }

    // sobrescribe el método de la clase padre agregando
    // los datos propios de la ropa y el calzado.
    @Override
    public void detallesProducto(){
        super.detallesProducto();
        System.out.printf("|Talla/Medida: %s | Color: %s | Material Principal: %s",talla , color, material);
    }
}

class Objetos{

    // Método polimórfico.
    // Recibe cualquier objeto de tipo Producto y ejecuta
    // el método correspondiente según la subclase recibida.
    static void imprimirDetalles(Producto producto){
        producto.detallesProducto();
    }

    // Método principal donde se crean los objetos
    // y se demuestra el funcionamiento del polimorfismo.
    static void main() {
        System.out.println("*** Creación de Productos ***");

        //Se instancia un producto de tipo Perecedero.
        Producto producto1 = new Perecedero(1, "Barra de Chocolate", 15.70, 50, "19/Jun/2027", "Ambiente");
        imprimirDetalles(producto1);

        // Se instancia un producto de tipo Electronico.
        Producto producto2 = new Electronico(2, "Control Remoto", 120.90, 30, "D515F4G2", 4);
        imprimirDetalles(producto2);

        // Se instancia un producto de tipo Ropa_Calzado.
        Producto producto3 = new Ropa_Calzado(3, "Playera", 150.50, 100, "XXL", "Celeste", "Algodón");
        imprimirDetalles(producto3);
    }
}
