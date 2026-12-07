import modelo.Mesa;
import modelo.Pedido;
import modelo.Producto;
import modelo.Restaurante;
import vista.ImpresoraRecibos;
import controlador.ControladorRestaurante;
import vista.VistaRestaurante;
import dao.ConexionBD;
import excepciones.PersistenciaException;
import java.sql.Connection;
import java.sql.SQLException;
import excepciones.PedidoInvalidoException;
import modelo.PedidoConServicio;
import modelo.Totalizable;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== PORTAFOLIO POO: RESTAURANTE =====");

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            System.out.println("Conexión JDBC con MySQL exitosa.");

        } catch (PersistenciaException | SQLException e) {

            System.out.println("No se pudo conectar a MySQL.");
        }


        // Crear el restaurante
        Restaurante restaurante =
                new Restaurante("Sabores de Heredia");


        // Crear el controlador MVC
        ControladorRestaurante controlador =
                new ControladorRestaurante(restaurante);

        // Crear la vista MVC
        VistaRestaurante vista =
                new VistaRestaurante();


        // Crear productos
        Producto hamburguesa =
                new Producto(1, "Hamburguesa", 3500);

        Producto jugo =
                new Producto(2, "Jugo natural", 1200);

        Producto casado =
                new Producto(3, "Casado", 4000);




        // Crear mesas
        Mesa mesa1 = new Mesa(1);
        Mesa mesa2 = new Mesa(2);

        // Agregación:
        // Los productos y las mesas se crean
        // independientemente del modelo.Restaurante.


        vista.mostrarMensaje(
                controlador.registrarProducto(hamburguesa)
        );



        vista.mostrarMensaje(
                controlador.registrarProducto(jugo)
        );


        vista.mostrarMensaje(
                controlador.registrarProducto(casado)
        );


        vista.mostrarMensaje(
                controlador.registrarMesa(mesa1)
        );



        vista.mostrarMensaje(
                controlador.registrarMesa(mesa2)
        );


        restaurante.mostrarCatalogo();

        // Crear primer pedido
        mesa1.ocuparMesa();

        Pedido pedido1 = new Pedido(101, mesa1);

        System.out.println(
                pedido1.agregarProducto(hamburguesa, 2)
        );

        System.out.println(
                pedido1.agregarProducto(jugo, 1)
        );

        // Probar cantidad no válida
        System.out.println(
                pedido1.agregarProducto(casado, 0)
        );

        vista.mostrarMensaje(
                controlador.registrarPedido(pedido1)
        );


        // Prueba del manejo de una excepción personalizada.
        try {

            pedido1.agregarProductoValidado(casado, 0);

        } catch (PedidoInvalidoException e) {

            vista.mostrarMensaje(
                    "Excepcion personalizada controlada: "
                            + e.getMessage()
            );
        }


        // Crear segundo pedido
        mesa2.ocuparMesa();

        Pedido pedido2 = new Pedido(102, mesa2);

        System.out.println(
                pedido2.agregarProducto(casado, 1)
        );


        vista.mostrarMensaje(
                controlador.registrarPedido(pedido2)
        );


        // Mostrar mesas y pedidos
        restaurante.mostrarMesas();
        restaurante.mostrarPedidos();

        // Dependencia:
        // modelo.Restaurante utiliza vista.ImpresoraRecibos.
        ImpresoraRecibos impresora =
                new ImpresoraRecibos();

        restaurante.imprimirRecibo(pedido1, impresora);

        // Pruebas de verificación
        System.out.println("===== VERIFICACIÓN =====");

        System.out.println(
                "Detalles del pedido 101: "
                        + pedido1.getCantidadDetalles()
        );

        System.out.println(
                "Total esperado pedido 101: ₡8200.0"
        );

        System.out.println(
                "Total obtenido pedido 101: ₡"
                        + pedido1.calcularTotal()
        );

        System.out.println(
                "Total esperado pedido 102: ₡4000.0"
        );

        System.out.println(
                "Total obtenido pedido 102: ₡"
                        + pedido2.calcularTotal()
        );


        // Demostración de herencia y polimorfismo.
        PedidoConServicio pedido3 =
                new PedidoConServicio(103, mesa1, 10);

        pedido3.agregarProducto(jugo, 1);

        Totalizable pedidoPolimorfico = pedido3;

        System.out.println(
                "Total pedido con servicio (10%): ₡"
                        + pedidoPolimorfico.calcularTotal()
        );


        // Liberar mesa
        mesa1.liberarMesa();

        System.out.println(
                "Estado final de mesa 1: " + mesa1
        );
    }
}
