package proyecto.modulo_mantenimiento_articulos;

public class articulos {
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private String marca;
    private String presentacion;
    private int stock;
    private String categoria;

    // la creacion del constructor
    public articulos(String codigo, String nombre, String descripcion, double precio, String marca,
                    String presentacion, int stock, String categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.marca = marca;
        this.presentacion = presentacion;
        this.stock = stock;
        this.categoria = categoria;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getPresentacion() { return presentacion; }
    public void setPresentacion(String presentacion) { this.presentacion = presentacion; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public void mostrar() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Precio: S/." + precio);
        System.out.println("Marca: " + marca);
        System.out.println("Presentacion: " + presentacion);
        System.out.println("Stock: " + stock);
        System.out.println("Categoria: " + categoria);
        System.out.println("-------------------------");
    }
}