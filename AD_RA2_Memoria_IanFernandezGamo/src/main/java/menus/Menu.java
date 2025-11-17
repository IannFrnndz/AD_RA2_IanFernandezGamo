package menus;

import DAO.ClienteDAO;
import DAO.LibroDAO;
import DAO.VentaDAO;
import model.Cliente;
import model.Libro;
import model.Venta;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private ClienteDAO clienteDAO = new ClienteDAO();
    private LibroDAO libroDAO = new LibroDAO();
    private VentaDAO ventaDAO = new VentaDAO();
    //private TransaccionesService transService = new TransaccionesService();

    public void mostrarMenu() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n===== MENÚ BookWorld =====");
            System.out.println("1. Crear libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Actualizar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("5. Listar clientes");
            System.out.println("6. Listar ventas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> crearLibro();
                case 2 -> listarLibro();
                case 3 -> actualizarLibro();
                case 4 -> eliminarLibro();
                case 5 -> listarCliente();
                case 6 -> listarVentas();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        }
    }

    // =================== MÉTODOS ===================

    private void crearLibro() {

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Genero id: ");
        int genero_id = sc.nextInt();



        Libro l = new Libro(0, genero_id, nombre);
        int id = libroDAO.crear(l);
        System.out.println("Libro creado con ID: " + id);
    }

    private void listarLibro() {
        List<Libro> libros = libroDAO.obtenerTodos();
        libros.forEach(System.out::println);
    }

    private void actualizarLibro() {
        System.out.print("ID del libro a actualizar: ");
        int id = Integer.parseInt(sc.nextLine());
        Optional<Libro> libOpt = libroDAO.obtenerPorId(id);
        if (libOpt.isEmpty()) {
            System.out.println("Libro no encontrado.");
            return;
        }
        Libro lib = libOpt.get();

        System.out.print("Nombre [" + lib.getNombre() + "]: ");
        String nombre = sc.nextLine();
        if (!nombre.isBlank()) lib.setNombre(nombre);

        System.out.print("Genero ID [" + lib.getGenero_id() + "]: ");
        int gen = sc.nextInt();
        lib.setGenero_id(gen);


        if (libroDAO.actualizar(lib)) {
            System.out.println("Libro actualizado correctamente.");
        } else {
            System.out.println("Error al actualizar libro.");
        }
    }

    private void eliminarLibro() {
        System.out.print("ID del libro a eliminar: ");
        int id = Integer.parseInt(sc.nextLine());
        if (libroDAO.eliminar(id)) {
            System.out.println("Libro eliminado correctamente.");
        } else {
            System.out.println("Error al eliminar libro.");
        }
    }

    private void listarCliente() {
        List<Cliente> clientes = clienteDAO.obtenerTodos();
        clientes.forEach(System.out::println);
    }

    private void listarVentas() {
        List<Venta> ventas = ventaDAO.obtenerTodos();
        ventas.forEach(System.out::println);
    }


//    private void transferirPresupuesto() {
//        System.out.print("ID proyecto origen: ");
//        int origen = Integer.parseInt(sc.nextLine());
//        System.out.print("ID proyecto destino: ");
//        int destino = Integer.parseInt(sc.nextLine());
//        System.out.print("Monto a transferir: ");
//        BigDecimal monto = new BigDecimal(sc.nextLine());
//
//        if (transService.transferirPresupuesto(origen, destino, monto)) {
//            System.out.println("Transferencia completada correctamente.");
//        } else {
//            System.out.println("Error en la transferencia.");
//        }
//    }
}
