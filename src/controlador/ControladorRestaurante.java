
package controlador;

import modelo.Mesa;
import modelo.Pedido;
import modelo.Producto;
import modelo.Restaurante;
import dao.ConexionBD;
import dao.ProductoDAO;
import excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.SQLException;

public class ControladorRestaurante {

    private Restaurante restaurante;

    public ControladorRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public String registrarProducto(Producto producto) {

        String resultado = restaurante.registrarProducto(producto);

        if (!resultado.equals("Producto registrado correctamente.")) {
            return resultado;
        }

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            ProductoDAO productoDAO = new ProductoDAO();
            productoDAO.guardarProducto(conexion, producto);

            return resultado + " Guardado en MySQL.";

        } catch (PersistenciaException | SQLException e) {

            return resultado
                    + " No se pudo guardar en MySQL: "
                    + e.getMessage();
        }
    }

    public String registrarMesa(Mesa mesa) {
        return restaurante.registrarMesa(mesa);
    }

    public String registrarPedido(Pedido pedido) {
        return restaurante.registrarPedido(pedido);
    }
}
