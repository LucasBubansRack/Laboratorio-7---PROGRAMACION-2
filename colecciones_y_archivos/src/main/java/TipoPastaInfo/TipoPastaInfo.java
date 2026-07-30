package TipoPastaInfo;

import TipoPasta.TipoPasta;

public class TipoPastaInfo implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private TipoPasta tipo;
    private double precio;

    public TipoPastaInfo() {
    }

    public TipoPastaInfo(TipoPasta tipo, double precio) {
        setTipo(tipo);
        setPrecio(precio);
    }

    public TipoPasta getTipo() {
        return tipo;
    }

    public void setTipo(TipoPasta tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de pasta no puede ser nulo.");
        }
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }
}
