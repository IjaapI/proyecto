
package proyecto.registrar_pedidos;

public class pedido {

    private String numeroPedido;
    private String fecha;
    private double total;
    private String dniCliente;
    private String nombres;
    private String apellidos;
    private detalles[] productos;
    private int contadorProductos;

    public pedido(String numeroPedido, String fecha, String dniCliente, String nombres, String apellidos) {
        this.numeroPedido = numeroPedido;
        this.fecha = fecha;
        this.dniCliente = dniCliente;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.productos = new detalles[100];
        this.contadorProductos = 0;
    }

    public void agregarProducto(detalles detalle) {
        if (contadorProductos < productos.length) {
            productos[contadorProductos++] = detalle;
        }
    }
    
    public String getnumeroPedido(){
        return numeroPedido;
    }
    
    public String getfecha(){
        return fecha;
    }
    
    public String getdniCliente(){
    return dniCliente;
    }
    
    public double total(){
        double total = 0;
        for (int i = 0; i < contadorProductos; i++) {
            total += productos[i].getSubtotal();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("=== CABECERA DEL PEDIDO ===");
        System.out.println("Pedido N°: " + numeroPedido);
        System.out.println("Fecha: " + fecha);
        System.out.println("Cliente: " + nombres + " " + apellidos + " (DNI: " + dniCliente + ")");
        System.out.println("===== DETALLE =====");

        double total = 0;
        for (int i = 0; i < contadorProductos; i++) {
            productos[i].mostrar();
            total += productos[i].getSubtotal();
        }

        System.out.println("TOTAL: S/. " + total);
    }
}