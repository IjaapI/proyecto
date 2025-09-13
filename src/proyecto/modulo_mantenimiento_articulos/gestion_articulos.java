
package proyecto.modulo_mantenimiento_articulos;

import java.util.Scanner;

public class gestion_articulos {
    Scanner sha = new Scanner(System.in);
    
    private articulos[] articulos;
    private int contador;
    
    public gestion_articulos(){
        articulos = new articulos[100];
        contador = 0;
    }

    // Registrar nuevo artículo
    public void registrarArticulo() {
        
        if (contador >= articulos.length) {
            System.out.println("Límite de artoculos alcanzado.");
            return;
        }

        System.out.print("Codigo: ");
        String codigo = sha.nextLine();

        if (buscarPorCodigo(codigo) != -1) {
            System.out.println("Ya existe un articulo con ese código.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sha.nextLine();
        System.out.print("Descripcion: ");
        String descripcion = sha.nextLine();
        System.out.print("Precio: ");
        double precio = Double.parseDouble(sha.nextLine());
        System.out.print("Marca: ");
        String marca = sha.nextLine();
        System.out.print("Presentacion: ");
        String presentacion = sha.nextLine();
        System.out.print("Stock: ");
        int stock = Integer.parseInt(sha.nextLine());
        System.out.print("Categoria: ");
        String categoria = sha.nextLine();

        articulos[contador++] = new articulos(codigo, nombre, descripcion, precio, marca, presentacion, stock, categoria);
        System.out.println("Artículo registrado.");
    }

    public void buscarPorNombre() {
        System.out.print("Nombre a buscar: ");
        String nombre = sha.nextLine().toLowerCase();

        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (articulos[i].getNombre().toLowerCase().contains(nombre)) {
                articulos[i].mostrar();
                encontrado = true;
            }
        }

        if (!encontrado) System.out.println("No se encontraron articulos con ese nombre.");
    }

    public void buscarPorCategoria() {
        System.out.print("Categorsa a buscar: ");
        String categoria = sha.nextLine().toLowerCase();

        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (articulos[i].getCategoria().toLowerCase().contains(categoria)) {
                articulos[i].mostrar();
                encontrado = true;
            }
        }

        if (!encontrado) System.out.println("No se encontraron articulos en esa categoria.");
    }

    public void modificarArticulo() {
        System.out.print("Codigo del artículo a modificar: ");
        String codigo = sha.nextLine();
        int pos = buscarPorCodigo(codigo);

        if (pos != -1) {
            articulos art = articulos[pos];

            System.out.print("Nuevo nombre (" + art.getNombre() + "): ");
            art.setNombre(sha.nextLine());

            System.out.print("Nueva descripcion (" + art.getDescripcion() + "): ");
            art.setDescripcion(sha.nextLine());

            System.out.print("Nuevo precio (" + art.getPrecio() + "): ");
            art.setPrecio(Double.parseDouble(sha.nextLine()));

            System.out.print("Nueva marca (" + art.getMarca() + "): ");
            art.setMarca(sha.nextLine());

            System.out.print("Nueva presentacion (" + art.getPresentacion() + "): ");
            art.setPresentacion(sha.nextLine());

            System.out.print("Nuevo stock (" + art.getStock() + "): ");
            art.setStock(Integer.parseInt(sha.nextLine()));

            System.out.print("Nueva categoría (" + art.getCategoria() + "): ");
            art.setCategoria(sha.nextLine());

            System.out.println("Articulo modificado.");
        } else {
            System.out.println("Articulo no encontrado.");
        }
    }

    public int buscarPorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (articulos[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }
     
    public articulos devolver1(int i) {
        return articulos[i];
    }
    
}