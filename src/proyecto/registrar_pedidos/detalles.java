
package proyecto.registrar_pedidos;

public class detalles {
    
    private String codigoProducto;
    private String nombre;
    private String descripcion;
    private int cantidad;
    private double precio;
    private double subtotal;

    public detalles(String codigoProducto, String nombre, String descripcion,int cantidad, double precio) {
        this.codigoProducto = codigoProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precio = precio;
        this.subtotal = cantidad * precio;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void mostrar() {
        System.out.println("Producto: " + nombre);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: S/. " + precio);
        System.out.println("Subtotal: S/. " + subtotal);
        System.out.println("---------------------------");
    }
}