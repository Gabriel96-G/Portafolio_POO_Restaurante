
package modelo;

public class PedidoConServicio extends Pedido {

    private double porcentajeServicio;

    public PedidoConServicio(int numero, Mesa mesa,
                             double porcentajeServicio) {

        super(numero, mesa);

        if (porcentajeServicio < 0) {
            this.porcentajeServicio = 0;
        } else {
            this.porcentajeServicio = porcentajeServicio;
        }
    }

    @Override
    public double calcularTotal() {

        double subtotal = super.calcularTotal();

        double servicio = subtotal * porcentajeServicio / 100;

        return subtotal + servicio;
    }
}
