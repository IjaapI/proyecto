package proyecto.clases;

import java.util.Scanner;
import proyecto.modulo_mantenimiento_clientes.*;
import proyecto.modulo_mantenimiento_articulos.*;
import proyecto.registrar_pedidos.*;

public class menu_principal {

    //creacion de objetos
    private gestion_clientes cliente = new gestion_clientes();
    private gestion_articulos articulo = new gestion_articulos();
    private gestion_pedidos pedidos = new gestion_pedidos();

    public void mostrarMenu() {
        Scanner sha = new Scanner(System.in);
        int opcion;

        // Aquí se le pasa el mismo objeto de los datos al constructor
        menu_clientes menu = new menu_clientes(cliente);
        menu_articulos menu1 = new menu_articulos(articulo);
        menu_pedidos menu2 = new menu_pedidos(pedidos);

        do {
            System.out.println("===== BOTICA =====");
            System.out.println("1. Mantenimiento de Clientes");
            System.out.println("2. Mantenimiento de Articulos");
            System.out.println("3. Registrar Pedido");
            System.out.println("4. Imprimir Pedido");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sha.nextInt();
            sha.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("-> Mantenimiento de Clientes");
                    menu.mostrarClientes();
                    break;
                case 2:
                    System.out.println("-> Mantenimiento de Articulos");
                    menu1.mostrararticulo();
                    break;
                case 3:
                    System.out.println("-> Registrar Pedido");
                    menu2.mostrarPedidos(cliente, articulo);
                    break;
                case 4:
                    System.out.println("-> Imprimir Pedido");
                    menu2.imprimir(cliente);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}