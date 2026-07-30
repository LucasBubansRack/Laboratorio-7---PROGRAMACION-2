package Pedido;

import Cliente.Cliente;
import ItemPedido.ItemPedido;
import MedioVenta.MedioVenta;
import PedidoInvalido.PedidoInvalidoException;

import java.util.ArrayList;

public class Pedido {
    private Cliente cliente;
    private MedioVenta medio;
    private ArrayList<ItemPedido> items = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(Cliente cliente, MedioVenta medio) {
        setCliente(cliente);
        setMedio(medio);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }
        this.cliente = cliente;
    }

    public MedioVenta getMedio() {
        return medio;
    }

    public void setMedio(MedioVenta medio) {
        if (medio == null) {
            throw new IllegalArgumentException("El medio de venta no puede ser nulo.");
        }
        this.medio = medio;
    }

    public ArrayList<ItemPedido> getItems() {
        return items;
    }

    public void setItems(ArrayList<ItemPedido> items) {
        if (items == null) {
            throw new IllegalArgumentException("La lista de ítems no puede ser nula.");
        }
        this.items = items;
    }

    public void agregarItem(ItemPedido item) {
        if (item == null) {
            throw new IllegalArgumentException("El ítem no puede ser nulo.");
        }
        this.items.add(item);
    }

    public double calcularTotal() {
        double total = 0.0;
        for (ItemPedido item : items) {
            if (item != null) {
                total += item.calcularSubtotal();
            }
        }
        return total;
    }

    public void mostrarResumen() {
        System.out.println("===== RESUMEN PEDIDO =====");
        System.out.println("Cliente: " + cliente.getNombre() + " " + cliente.getApellido());
        System.out.println("Mail: " + cliente.getMail());
        System.out.println("Teléfono: " + cliente.getTelefono());
        System.out.println("Dirección: " + cliente.getDireccion());
        System.out.println("Medio de venta: " + medio);
        System.out.println("Items: ");
        for (ItemPedido item : items) {
            System.out.println(" - " + item.getPasta().getTipo()
                    + " | Cantidad/Peso: " + item.getCantidad()
                    + " | Precio unitario: $" + item.getPasta().getPrecio()
                    + " | Subtotal: $" + item.calcularSubtotal());
        }
        System.out.printf("TOTAL: $%.2f\n", calcularTotal());
        System.out.println("==========================");
    }

}
