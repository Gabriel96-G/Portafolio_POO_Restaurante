package vista;

import modelo.Pedido;

public class ImpresoraRecibos {

    // Recibe un modelo.Pedido para mostrar su recibo.
    public void imprimirPedido(Pedido pedido) {

        if (pedido == null) {

            System.out.println("No hay pedido para imprimir.");

        } else {

            System.out.println("===== RECIBO =====");

            new VistaRestaurante().mostrarPedido(pedido);

            System.out.println("==================");
        }
    }
}
