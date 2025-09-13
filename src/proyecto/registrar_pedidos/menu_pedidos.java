
package proyecto.registrar_pedidos;

import proyecto.modulo_mantenimiento_clientes.gestion_clientes;
import proyecto.modulo_mantenimiento_articulos.gestion_articulos;

// Menú del módulo de pedidos

public class menu_pedidos {

    private gestion_pedidos guardar;

    public menu_pedidos(gestion_pedidos guardar) {
        this.guardar = guardar;
    }

    public void mostrarPedidos(gestion_clientes clientes, gestion_articulos articulos) {
        System.out.println("=== REGISTRO DE PEDIDOS ===");
        guardar.registrarPedido(clientes, articulos);
    }
    
    public void imprimir(gestion_clientes cliente){
    guardar.imprimir(cliente);
    }
}