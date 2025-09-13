package proyecto.modulo_mantenimiento_articulos;

import java.util.Scanner;

public class menu_articulos {
    
    private gestion_articulos articulo;

    //construtor que va recibe el objeto
    public menu_articulos(gestion_articulos guardar) {
        this.articulo = guardar;
    }

    public void mostrararticulo() {
        Scanner sha = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENU DE ARTICULOS ===");
            System.out.println("1. Registrar articulo");
            System.out.println("2. Buscar por nombre");
            System.out.println("3. Buscar por categor1a");
            System.out.println("4. Modificar articulo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sha.nextInt();

            switch (opcion) {
                case 1 -> articulo.registrarArticulo();
                case 2 -> articulo.buscarPorNombre();
                case 3 -> articulo.buscarPorCategoria();
                case 4 -> articulo.modificarArticulo();
                case 0 -> System.out.println("Saliendo del modulo articulos...");
                default -> System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);
    }
}