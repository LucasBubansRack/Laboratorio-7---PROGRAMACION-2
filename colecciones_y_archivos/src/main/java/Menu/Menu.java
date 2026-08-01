package Menu;

import Cliente.Cliente;
import Gestion.GestionPedidos;
import ItemPedido.ItemPedido;
import MedioVenta.MedioVenta;
import Pedido.Pedido;
import PedidoInvalido.PedidoInvalidoException;
import TipoPasta.TipoPasta;
import TipoPastaInfo.TipoPastaInfo;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.EnumMap;
//import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;


public class Menu {
    private final Scanner sc = new Scanner(System.in);
    private final Map<TipoPasta, Double> precios = new EnumMap<>(TipoPasta.class);
    /*
    En lugar de usar un HashMap genérico, usa EnumMap, que es una implementación especial de Java diseñada específicamente para cuando las claves son de un enum (TipoPasta).
    Es extremadamente rápida, consume menos memoria y garantiza que solo puedas usar valores válidos del enum TipoPasta. Pasarle TipoPasta.class le permite saber internamente qué enum estará administrando.
     */
    private final GestionPedidos gestion = new GestionPedidos();

    public void iniciar() {
        configurarPrecios();

        int opcion = 0;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1:
                    registrarNuevoPedido();
                    break;
                case 2:
                    buscarPedido();
                    break;
                case 3:
                    gestion.listarPedidos();
                    break;
                case 4:
                    eliminarPedido();
                    break;
                case 5:
                    exportarTexto();
                    break;
                case 6:
                    guardarDatos();
                    break;
                case 7:
                    recuperarDatos();
                    break;
                case 8:
                    System.out.println("Gracias por usar el sistema de Mat-Noodles SRL!");
                    break;
                default:
                    System.out.println("Opcion invalida. ingrese un valor entre 1 y 8.");
            }
            System.out.println();
        } while (opcion != 8);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("===== MAT-NOODLES SRL =====");
        System.out.println("1. Agregar pedido");
        System.out.println("2. Buscar pedido");
        System.out.println("3. Listar pedidos");
        System.out.println("4. Eliminar pedido");
        System.out.println("5. Exportar pedidos a TXT");
        System.out.println("6. Guardar pedidos (Serialización)");
        System.out.println("7. Recuperar pedidos (Deserialización)");
        System.out.println("8. Salir");
    }

    private void configurarPrecios() {
        System.out.println("=== CONFIGURACIÓN DE PRECIOS ===");
        precios.put(TipoPasta.FIDEOS_AL_HUEVO, leerDouble("Precio Fideos al huevo ($/kg): "));
        precios.put(TipoPasta.RAVIOLES, leerDouble("Precio Ravioles ($/caja): "));
        precios.put(TipoPasta.ÑOQUIS, leerDouble("Precio Ñoquis ($/kg): "));
        precios.put(TipoPasta.AGNOLOTIS, leerDouble("Precio Agnolotis ($/caja): "));
        System.out.println();
    }

    private void registrarNuevoPedido() {
        System.out.println("\n--- REGISTRAR NUEVO PEDIDO ---");
        int numPedido = leerEntero("Num de pedido: ");

        if (gestion.buscarPedido(numPedido) != null) {
            System.out.println("ERROR: Ya existe un pedido con el número " + numPedido);
            return;
        }

        Cliente cliente = registrarCliente();
        MedioVenta medio = solicitarMedioVenta();

        Pedido pedido = new Pedido(numPedido, cliente, medio);
        cargarItemsPedido(pedido);

        try {
            gestion.agregarPedido(pedido);
            System.out.println(" Pedido N° " + numPedido + " registrado exitosamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR AL REGISTRAR: " + e.getMessage());
        }
    }

    private void buscarPedido() {
        System.out.println("\n--- BUSCAR PEDIDO ---");
        int num = leerEntero("Ingrese el num de pedido a buscar: ");
        Pedido p = gestion.buscarPedido(num);
        if (p != null) {
            p.mostrarResumen();
        } else {
            System.out.println("No se encontro ningun pedido con el num " + num);
        }
    }

    private void eliminarPedido() {
        System.out.println("\n--- ELIMINAR PEDIDO ---");
        int num = leerEntero("Ingrese el número de pedido a eliminar: ");
        boolean eliminado = gestion.eliminarPedido(num);
        if (eliminado) {
            System.out.println(" Pedido N° " + num + " eliminado correctamente.");
        } else {
            System.out.println("No se encontro el pedido N° " + num);
        }
    }

    private void exportarTexto() {
        System.out.println("\n--- EXPORTAR PEDIDOS A TXT ---");
        try {
            gestion.exportarATexto("pedidos.txt");
            System.out.println(" Pedidos exportados exitosamente a 'pedidos.txt'.");
        } catch (IllegalStateException e) {
            System.out.println("ADVERTENCIA: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("ERROR DE ESCRITURA: No se pudo exportar el archivo. " + e.getMessage());
        }
    }

    private void guardarDatos() {
        System.out.println("\n--- GUARDAR DATOS (SERIALIZACIÓN) ---");
        try {
            gestion.guardarSerializado("pedidos.dat");
            System.out.println(" Datos guardados correctamente en 'pedidos.dat'.");
        } catch (IOException e) {
            System.out.println("ERROR DE ESCRITURA: Ocurrió un error al guardar los datos. " + e.getMessage());
        }
    }

    private void recuperarDatos() {
        System.out.println("\n--- RECUPERAR DATOS (DESERIALIZACIÓN) ---");
        try {
            gestion.recuperarSerializado("pedidos.dat");
            System.out.println(" Datos recuperados exitosamente desde 'pedidos.dat'.");
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: El archivo 'pedidos.dat' no existe. Guarde datos previamente.");
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: Estructura de clase incompatible al leer los datos.");
        } catch (IOException e) {
            System.out.println("ERROR DE LECTURA: Ocurrió un problema al leer el archivo. " + e.getMessage());
        }
    }

    private Cliente registrarCliente() {
        System.out.println("\n=== DATOS DEL CLIENTE ===");
        String nombre = leerNombreValido("Nombre: ");
        String apellido = leerNombreValido("Apellido: ");

        System.out.print("Mail: ");
        String mail = sc.nextLine();

        System.out.print("Tel: ");
        String telefono = sc.nextLine();

        System.out.print("Direccion: ");
        String direccion = sc.nextLine();

        return new Cliente(nombre, apellido, mail, telefono, direccion);
    }

    private String leerNombreValido(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine();
            if (texto == null || texto.trim().isEmpty()) {
                System.out.println("ERROR: El campo no puede estar vacío.");
                continue;
            }
            if (texto.matches(".*\\d.*")) {
                System.out.println("ERROR: No se permiten numers. Intente nuevamente.");
                continue;
            }
            return texto;
        }
    }

    private MedioVenta solicitarMedioVenta() {
        System.out.println("\n=== MEDIO DE VENTA ===");
        System.out.println("1- Tel\n2- Web\n3- Redes Sociales");

        while (true) {
            int opcion = leerEntero("Seleccione opcion (1-3): ");
            switch (opcion) {
                case 1: return MedioVenta.TELEFONO;
                case 2: return MedioVenta.WEB;
                case 3: return MedioVenta.REDES_SOCIALES;
                default: System.out.println("Opcion invalida. Ingrese 1, 2 o 3.");
            }
        }
    }

    private void cargarItemsPedido(Pedido pedido) {
        char continuar;
        do {
            System.out.println("\n=== TIPO DE PASTA ===");
            System.out.println("1- Fideos al huevo\n2- Ravioles\n3- Ñoquis\n4- Agnolotis");

            int opcion = leerEntero("Seleccione una pasta (1-4): ");
            TipoPasta tipoElegido = null;

            switch (opcion) {
                case 1: tipoElegido = TipoPasta.FIDEOS_AL_HUEVO; break;
                case 2: tipoElegido = TipoPasta.RAVIOLES; break;
                case 3: tipoElegido = TipoPasta.ÑOQUIS; break;
                case 4: tipoElegido = TipoPasta.AGNOLOTIS; break;
                default:
                    System.out.println("Tipo de pasta no existente. Seleccione entre 1 y 4.");
                    continuar = 'S';
                    continue;
            }

            double precio = precios.get(tipoElegido);
            TipoPastaInfo pastaInfo = new TipoPastaInfo(tipoElegido, precio);

            boolean itemValido = false;
            while (!itemValido) {
                try {
                    double cantidad = leerDouble("Ingrese cantidad/peso: ");
                    ItemPedido item = new ItemPedido(pastaInfo, cantidad);
                    pedido.agregarItem(item);
                    itemValido = true;
                } catch (PedidoInvalidoException e) {
                    System.out.println("ERROR DE CANTIDAD/PESO: " + e.getMessage() + " Intente de nuevo ");
                }
            }

            System.out.print("\nAgregar otro item? (S/N): ");
            String res = sc.nextLine().trim().toUpperCase();
            continuar = res.isEmpty() ? 'N' : res.charAt(0);

        } while (continuar == 'S');
    }

    // metodos auxiliares para evitar que InputMismatchException detenga el programa
    private double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = sc.nextLine().trim().replace(',', '.');
                double valor = Double.parseDouble(entrada);

                if (valor <= 0) {
                    System.out.println("ERROR: El valor debe ser mayor a 0.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Ingrese un número válido.");
            }
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = sc.nextLine().trim();
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Debe ingresar un número entero válido.");
            }
        }
    }
}
