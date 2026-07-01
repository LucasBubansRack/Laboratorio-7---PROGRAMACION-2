package Main;

import Cliente.Cliente;
import GestorPedidos.AdministrarPedido;
import ItemPedido.ItemPedido;
import MedioVenta.MedioVenta;
import Pedido.Pedido;
import PedidoInvalido.PedidoInvalidoException;
import TipoPasta.TipoPasta;
import TipoPastaInfo.TipoPastaInfo;

import javax.swing.*;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<AdministrarPedido> pedidos = new ArrayList<>();

        try {

            // CARGO LOS PRECIOS DE LOS PRODUCTOS
            JOptionPane.showMessageDialog(null,"CARGA DE PRECIOS");
            double precioFideos = Double.parseDouble(JOptionPane.showInputDialog("Precio Fideos al huevo ($/kg): "));
            double precioRavioles = Double.parseDouble(JOptionPane.showInputDialog("Precio Ravioles ($/caja): "));
            double precioNoquis = Double.parseDouble(JOptionPane.showInputDialog("Precio Ñoquis ($/kg): "));
            double precioAgnolotis = Double.parseDouble(JOptionPane.showInputDialog("Precio Agnolotis ($/caja): "));


            // CARGO LOS DATOS DEL CLIENTE
            JOptionPane.showInputDialog("=== DATOS DEL CLIENTE ===");
            String nombre = JOptionPane.showInputDialog("Nombre: ");
            String apellido = JOptionPane.showInputDialog("Apellido: ");
            String mail = JOptionPane.showInputDialog("Mail: ");
            String telefono = JOptionPane.showInputDialog("Telefono: ");
            String direccion = JOptionPane.showInputDialog("Direccion: ");

            Cliente cliente = new Cliente(
                    nombre,
                    apellido,
                    mail,
                    telefono,
                    direccion
            );

            // MEDIO DE VENTA
            JOptionPane.showMessageDialog(null,"=== MEDIO DE VENTA ===");
            int opcion = Integer.parseInt(JOptionPane.showInputDialog("1- Telefono" + "\n2- Web" + "\n3- Redes Sociales")) ;
            //JOptionPane.showInputDialog();
            //JOptionPane.showInputDialog();

            MedioVenta medio;

            switch (opcion) {
                case 1:
                    medio = MedioVenta.TELEFONO;
                    break;
                case 2:
                    medio = MedioVenta.WEB;
                    break;
                case 3:
                    medio = MedioVenta.REDES_SOCIALES;
                    break;
                default:
                    throw new IllegalArgumentException("Medio de venta invalido.");
            }

            Pedido pedido = new Pedido(cliente, medio);

            // ITEMS DEL PEDIDO
            char continuar;
            do {
                int tipo = Integer.parseInt(JOptionPane.showInputDialog("TIPO DE PASTA:" + "\n1- Fideos al huevo" +
                        "\n2- Ravioles" + "\n3- Ñoquis" + "\n4- Agnolotis"));

                TipoPastaInfo pastaInfo;
                double cantidad;

                switch (tipo) {

                    case 1:
                        cantidad = Double.parseDouble(JOptionPane.showInputDialog("Kg de fideos: "));

                        pastaInfo = new TipoPastaInfo(
                                TipoPasta.FIDEOS_AL_HUEVO,
                                precioFideos
                        );

                        pedido.agregarItem(
                                new ItemPedido(pastaInfo, cantidad)
                        );

                        break;

                    case 2:
                        cantidad = Double.parseDouble(JOptionPane.showInputDialog("Cantidad de cajas: "));

                        pastaInfo = new TipoPastaInfo(
                                TipoPasta.RAVIOLES,
                                precioRavioles
                        );

                        pedido.agregarItem(
                                new ItemPedido(pastaInfo, cantidad)
                        );

                        break;

                    case 3:
                        cantidad = Double.parseDouble(JOptionPane.showInputDialog("Kg de ñoquis: "));

                        pastaInfo = new TipoPastaInfo(
                                TipoPasta.ÑOQUIS,
                                precioNoquis
                        );

                        pedido.agregarItem(
                                new ItemPedido(pastaInfo, cantidad)
                        );

                        break;

                    case 4:
                        cantidad = Double.parseDouble(JOptionPane.showInputDialog("Cantidad de cajas: "));

                        pastaInfo = new TipoPastaInfo(
                                TipoPasta.AGNOLOTIS,
                                precioAgnolotis
                        );

                        pedido.agregarItem(
                                new ItemPedido(pastaInfo, cantidad)
                        );

                        break;

                    default:
                        throw new IllegalArgumentException("Tipo de pasta inexistente.");
                }
                continuar = JOptionPane.showInputDialog("Agregar otro item? (S/N): ").charAt(0);

            } while (continuar == 'S');

            // RESUMEN
            System.out.println("\n======================");
            pedido.mostrarResumen();
            System.out.println("======================");

            System.out.printf(
                    "\nTOTAL A PAGAR: $%.2f\n",
                    pedido.calcularTotal()
            );

        }

        catch (PedidoInvalidoException e) {
            System.out.println("ERROR DE PEDIDO: " + e.getMessage());
        }

        catch (InputMismatchException e) {
            System.out.println("ERROR: ingreso un dato de tipo incorrecto.");
        }

        catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        catch (ArithmeticException e) {
            System.out.println("ERROR ARITMÉTICO: " + e.getMessage());
        }

        catch (Exception e) {
            System.out.println("ERROR GENERAL: " + e.getMessage());
        }

        finally {
            sc.close();
        }
    }
}
