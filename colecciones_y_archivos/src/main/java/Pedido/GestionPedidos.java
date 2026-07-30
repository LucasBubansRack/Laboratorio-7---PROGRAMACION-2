package Gestion;

import Pedido.Pedido;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;

public class GestionPedidos {
    private ArrayList<Pedido> listaPedidos = new ArrayList<>();

    public void agregarPedido(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo");
        }
        // Verificar que no exista otro pedido con el mismo número
        if (buscarPedido(pedido.getNumeroPedido()) != null) {
            throw new IllegalArgumentException("Ya existe un pedido registrado con el num " + pedido.getNumeroPedido());
        }
        listaPedidos.add(pedido);
    }

    public Pedido buscarPedido(int numeroPedido) {
        for (Pedido p : listaPedidos) {
            if (p.getNumeroPedido() == numeroPedido) {
                return p;
            }
        }
        return null;
    }

    public void listarPedidos() {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados en el sistema.");
        }
        for (Pedido p : listaPedidos) {
            p.mostrarResumen();
            System.out.println();
        }
    }

    public boolean eliminarPedido(int numeroPedido) {
        Iterator<Pedido> iterator = listaPedidos.iterator();
        while (iterator.hasNext()) {
            Pedido p = iterator.next();
            if (p.getNumeroPedido() == numeroPedido) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public void exportarATexto(String nombreArchivo) throws IOException {
        if (listaPedidos.isEmpty()) {
            throw new IllegalStateException("No hay pedidos para exportar.");
        }

        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(nombreArchivo)))) {
            for (Pedido p : listaPedidos) {
                writer.println("Pedido: " + p.getNumeroPedido());
                writer.println("Cliente: " + p.getCliente().getNombre() + " " + p.getCliente().getApellido());
                writer.println("Canal: " + p.getMedio());
                writer.printf("Importe: %.2f\n", p.calcularTotal());
                writer.println();
            }
        }
    }

    public void guardarSerializado(String nombreArchivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            oos.writeObject(listaPedidos);
        }
    }

    @SuppressWarnings("unchecked")
    public void recuperarSerializado(String nombreArchivo) throws IOException, ClassNotFoundException {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            throw new FileNotFoundException("El archivo '" + nombreArchivo + "' no existe.");
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            this.listaPedidos = (ArrayList<Pedido>) ois.readObject();
        }
    }

    public ArrayList<Pedido> getListaPedidos() {
        return listaPedidos;
    }
}