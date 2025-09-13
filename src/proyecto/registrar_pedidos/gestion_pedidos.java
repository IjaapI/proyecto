
package proyecto.registrar_pedidos;

import proyecto.modulo_mantenimiento_clientes.*;
import proyecto.modulo_mantenimiento_articulos.*;
import java.util.Scanner;

// Clase que gestiona el registro de pedidos
public class gestion_pedidos {
    
    Scanner sha = new Scanner(System.in);
    
    private pedido[]pedidos  = new pedido[100];
    private int contador = 0;
    

    public void registrarPedido(gestion_clientes datoscliente, gestion_articulos datosArticulo) {
        if (contador >= pedidos.length) {
            System.out.println("Límite de pedidos alcanzado.");
            return;
        }

        System.out.print("Ingrese numero de pedido: ");
        String numero = sha.nextLine();
        System.out.print("Ingrese fecha (dd/mm/yyyy): ");
        String fecha = sha.nextLine();

        System.out.print("Ingrese DNI del cliente: ");
        String dni = sha.nextLine();
        int posicionCliente = datoscliente.buscarPorDni(dni);
        if (posicionCliente == -1) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        clientes cli = datoscliente.devolver(posicionCliente);

        pedido nuevo = new pedido(numero, fecha, dni, cli.getNombres(), cli.getApellidos());

        // Ingreso de productos
        while (true) {
            System.out.print("Codigo del producto: ");
            String codigo = sha.nextLine();

            int posicionArticulo = datosArticulo.buscarPorCodigo(codigo);
            if (posicionArticulo == -1) {
                System.out.println("Producto no encontrado.");
                continue;
            }

            articulos art = datosArticulo.devolver1(posicionArticulo);

            System.out.print("Cantidad: ");
            int cantidad = Integer.parseInt(sha.nextLine());

            detalles detalle = new detalles(
                codigo, art.getNombre(), art.getDescripcion(), cantidad, art.getPrecio());
            
            nuevo.agregarProducto(detalle);

            System.out.print("¿Desea agregar otro producto? (s/n): ");
            if (!sha.nextLine().equalsIgnoreCase("s")) break;
        }

        pedidos[contador++] = nuevo;
        System.out.println("Pedido registrado correctamente.");
        nuevo.mostrarPedido();
    }
        // Módulo para imprimir todos los pedidos realizados por un cliente usando su DNI
    public void imprimir(gestion_clientes datosclientes) {
        
        System.out.print("Ingrese DNI del cliente: ");
        String dni = sha.nextLine();

        // Buscar al cliente por DNI
        int lugarCliente = datosclientes.buscarPorDni(dni);
        if (lugarCliente == -1) {
            System.out.println("❌ Cliente no encontrado.");
            return;
        }

        clientes cli = datosclientes.devolver(lugarCliente);

        System.out.println("================================================================================");
        System.out.printf("%-12s %-25s %-15s %-15s %-12s\n", 
            "Cod.cliente", "Cliente", "N° Pedido", "Fecha", "Monto");
        System.out.println("--------------------------------------------------------------------------------");

        boolean tienePedidos = false;

        for (int i = 0; i < contador; i++) {
            if (pedidos[i] != null && pedidos[i].getdniCliente().equals(dni)) {
                tienePedidos = true;
                System.out.printf("%-12s %-25s %-15s %-15s S/.%.2f\n",
                    cli.getDni(),
                    cli.getNombres() + " " + cli.getApellidos(),
                    pedidos[i].getnumeroPedido(),
                    pedidos[i].getfecha(),
                    pedidos[i].total());
            }
        }

        if (!tienePedidos) {
            System.out.println("⚠️ Este cliente no tiene pedidos registrados.");
        }

        System.out.println("================================================================================");
    }
}