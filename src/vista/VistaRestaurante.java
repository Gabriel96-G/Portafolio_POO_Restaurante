
package vista;

import modelo.Restaurante;
import modelo.Pedido;

public class VistaRestaurante {

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarTitulo(String titulo) {
        System.out.println("===== " + titulo + " =====");
    }

    // Mostrar los productos registrados en el restaurante
    public void mostrarCatalogo(Restaurante restaurante) {

        if (restaurante == null) {
            return;
        }

        mostrarTitulo("MENÚ DE " + restaurante.getNombre());

        for (int i = 0; i < restaurante.getCantidadProductos(); i++) {
            System.out.println(restaurante.getProducto(i));
        }
    }

    // Mostrar las mesas registradas en el restaurante
    public void mostrarMesas(Restaurante restaurante) {

        if (restaurante == null) {
            return;
        }

        mostrarTitulo("MESAS");

        for (int i = 0; i < restaurante.getCantidadMesas(); i++) {
            System.out.println(restaurante.getMesa(i));
        }
    }

    // Mostrar los datos de un pedido
    public void mostrarPedido(Pedido pedido) {

        if (pedido == null) {
            return;
        }

        System.out.println(
                "Pedido #" + pedido.getNumero()
                        + " - Mesa " + pedido.getMesa().getNumero()
        );

        for (int i = 0; i < pedido.getCantidadDetalles(); i++) {
            System.out.println(pedido.getDetalle(i));
        }

        System.out.println(
                "Total del pedido: ₡" + pedido.calcularTotal()
        );
    }

    // Mostrar los pedidos registrados en el restaurante
    public void mostrarPedidos(Restaurante restaurante) {

        if (restaurante == null) {
            return;
        }

        mostrarTitulo("PEDIDOS");

        for (int i = 0; i < restaurante.getCantidadPedidos(); i++) {
            mostrarPedido(restaurante.getPedido(i));
        }
    }
}
