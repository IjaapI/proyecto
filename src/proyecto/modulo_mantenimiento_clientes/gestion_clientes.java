
package proyecto.modulo_mantenimiento_clientes;

import java.util.Scanner;

public class gestion_clientes {
    Scanner sha = new Scanner(System.in);

    // Arreglo de objetos Cliente y contador de cuantos clientes estan registrados
    private clientes[] clientes;
    private int contador;
    
    // Constructor: inicializa el arreglo con tamaño 100
    public gestion_clientes() {
        clientes = new clientes[100];
        contador = 0;
    }

    // Método para registrar un cliente
    public void registrarCliente() {
        if (contador >= clientes.length) {
            System.out.println("Límite de clientes alcanzado.");
            return;
        }

        System.out.print("DNI: ");
        String dni = sha.nextLine();


        // Verificamos si ya existe ese cliente
        if (buscarPorDni(dni) != -1) {
            System.out.println("Cliente ya registrado.");
            return;
        }

        // Pedimos los demás datos
        System.out.print("Nombres: ");
        String nombres = sha.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sha.nextLine();
        System.out.print("Direccion: ");
        String direccion = sha.nextLine();
        System.out.print("Distrito: ");
        String distrito = sha.nextLine();
        System.out.print("Correo: ");
        String correo = sha.nextLine();
        System.out.print("Celular: ");
        String celular = sha.nextLine();

        // Creamos el cliente y lo agregamos al arreglo
        clientes[contador++] = new clientes(dni, nombres, apellidos, direccion, distrito, correo, celular);
        System.out.println("Cliente registrado.");
    }

    // Método para mostrar todos los clientes
    public void mostrarClientes() {
        if (contador == 0) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (int i = 0; i < contador; i++) {
            clientes[i].mostrar(); // Mostramos cada cliente
        }
    }

    // Método para buscar un cliente por su DNI
    public void buscarCliente() {
        System.out.print("Ingrese DNI: ");
        String dni = sha.nextLine();
        int buscandocliente = buscarPorDni(dni);

        if (buscandocliente != -1) {
            clientes[buscandocliente].mostrar();
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    // Método para modificar los datos de un cliente
    public void modificarCliente() {
        System.out.print("Ingrese DNI del cliente a modificar: ");
        String dni = sha.nextLine();
        int modificar = buscarPorDni(dni);

        if (modificar != -1) {
            clientes c = clientes[modificar];

            // Pedimos los nuevos datos
            System.out.print("Nuevo nombre (" + c.getNombres() + "): ");
            c.setNombres(sha.nextLine());

            System.out.print("Nuevo apellido (" + c.getApellidos() + "): ");
            c.setApellidos(sha.nextLine());

            System.out.print("Nueva dirección (" + c.getDireccion() + "): ");
            c.setDireccion(sha.nextLine());

            System.out.print("Nuevo distrito (" + c.getDistrito() + "): ");
            c.setDistrito(sha.nextLine());

            System.out.print("Nuevo correo (" + c.getCorreo() + "): ");
            c.setCorreo(sha.nextLine());

            System.out.print("Nuevo celular (" + c.getCelular() + "): ");
            c.setCelular(sha.nextLine());

            System.out.println("Cliente modificado.");
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    // Método para eliminar un cliente
    public void eliminarCliente() {
        System.out.print("Ingrese DNI del cliente a eliminar: ");
        String dni = sha.nextLine();
        int eliminar = buscarPorDni(dni);

        if (eliminar != -1) {
            // Movemos todos los clientes una pocision menos
            for (int i = eliminar; i < contador - 1; i++) {
                clientes[i] = clientes[i + 1];
            }

            // Disminuir contador y borrar la última posición del arreglo
            clientes[--contador] = null;
            System.out.println("Cliente eliminado.");
        } else {
            System.out.println("Cliente inexistente.");
        }
    }

    // busca un cliente por DNI y devuelve su posición
    public int buscarPorDni(String dni) {
        for (int i = 0; i < contador; i++) {
            if (clientes[i].getDni().equals(dni)) {
                return i;
            }
        }
        return -1;
    }
    
        public clientes devolver(int i) {
        return clientes[i];
    }
    
}