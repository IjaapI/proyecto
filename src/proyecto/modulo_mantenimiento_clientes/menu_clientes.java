package proyecto.modulo_mantenimiento_clientes;

import java.util.Scanner;

public class menu_clientes {

    private gestion_clientes cliente;

    // Constructor que va recibir el objeto para guardarlo
    public menu_clientes(gestion_clientes guardar) {
        this.cliente = guardar;
    }

    public void mostrarClientes() {
        Scanner sha = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENU DE CLIENTES =====");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Mostrar clientes");
            System.out.println("3. Buscar cliente");
            System.out.println("4. Modificar cliente");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion:");
            opcion = sha.nextInt();

            switch (opcion) {
                case 1 -> cliente.registrarCliente();
                case 2 -> cliente.mostrarClientes();
                case 3 -> cliente.buscarCliente();
                case 4 -> cliente.modificarCliente();
                case 5 -> cliente.eliminarCliente();
                case 0 -> System.out.println("Saliendo del modulo clientes...");
                default -> System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

}
