package ItemPedido;

import PedidoInvalido.PedidoInvalidoException;
import TipoPasta.TipoPasta;
import TipoPastaInfo.TipoPastaInfo;

public class ItemPedido implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private TipoPastaInfo pasta;
    private double cantidad;

    public ItemPedido(TipoPastaInfo pasta, double cantidad) throws PedidoInvalidoException {
        setPasta(pasta);
        setCantidad(cantidad);
    }

    public TipoPastaInfo getPasta() {
        return pasta;
    }

    public void setPasta(TipoPastaInfo pasta) {
        if (pasta == null) {
            throw new IllegalArgumentException("La pasta no puede ser nula. ");
        }
        this.pasta = pasta;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) throws PedidoInvalidoException {
        if (pasta == null) {
            throw new IllegalStateException("Debe asignar un tipo de pasta antes de establecer la cantidad.");
        }

        if (pasta.getTipo() == TipoPasta.RAVIOLES || pasta.getTipo() == TipoPasta.AGNOLOTIS) {
            // validacion cajas
            if (cantidad <= 0) {
                throw new PedidoInvalidoException("La cantidad de cajas debe ser mayor a 0.");
            }
            if (cantidad % 1 != 0) {
                throw new PedidoInvalidoException("Las cajas deben ser un número entero.");
            }
        } else {
            // validacion kg
            if (cantidad <= 0) {
                throw new PedidoInvalidoException("Los kg deben ser mayores a 0.");
            }
            if (cantidad > 10) {
                throw new PedidoInvalidoException("No se pueden pedir más de 10 kg.");
            }
        }

        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return cantidad * pasta.getPrecio();
    }
}