package pe.edu.isil;

import pe.edu.isil.dao.JpaUtil;
import pe.edu.isil.model.Cliente;
import pe.edu.isil.model.Producto;
import pe.edu.isil.model.Venta;
import pe.edu.isil.service.GestionTiendaService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionTiendaService service = new GestionTiendaService();

        // Asegura al menos un cliente inicial para pruebas de venta
        if (service.listarClientes().isEmpty()) {
            service.registrarCliente("74859612", "Ana Torres", "VIP");
        }

        int opcion;
        do {
            System.out.println("\n==========================================");
            System.out.println("   SISTEMA DE GESTIÓN TIENDATECH (JPA)");
            System.out.println("==========================================");
            System.out.println("1. Listar productos (ordenados por precio)");
            System.out.println("2. Agregar producto");
            System.out.println("3. Editar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Buscar producto por nombre");
            System.out.println("6. Registrar cliente");
            System.out.println("7. Registrar venta (Polimorfismo + Stock)");
            System.out.println("8. Listar historial de ventas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un número válido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1 -> {
                        List<Producto> lista = service.listarProductosOrdenadosPorPrecio();
                        if (lista.isEmpty()) {
                            System.out.println("No hay productos registrados.");
                        } else {
                            lista.forEach(System.out::println);
                        }
                    }
                    case 2 -> {
                        System.out.print("Código (ej. P001): ");
                        String codigo = sc.nextLine();
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Precio (S/): ");
                        double precio = Double.parseDouble(sc.nextLine());
                        System.out.print("Stock inicial: ");
                        int stock = Integer.parseInt(sc.nextLine());

                        service.agregarProducto(codigo, nombre, precio, stock);
                        System.out.println("Producto guardado en BD con JPA.");
                    }
                    case 3 -> {
                        System.out.print("Código del producto a editar: ");
                        String codigo = sc.nextLine();
                        System.out.print("Nuevo nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Nuevo precio (S/): ");
                        double precio = Double.parseDouble(sc.nextLine());
                        System.out.print("Nuevo stock: ");
                        int stock = Integer.parseInt(sc.nextLine());

                        service.editarProducto(codigo, nombre, precio, stock);
                        System.out.println("Producto actualizado correctamente.");
                    }
                    case 4 -> {
                        System.out.print("Código del producto a eliminar: ");
                        String codigo = sc.nextLine();
                        service.eliminarProducto(codigo);
                        System.out.println("Producto eliminado de la BD.");
                    }
                    case 5 -> {
                        System.out.print("Texto a buscar: ");
                        String texto = sc.nextLine();
                        List<Producto> resultados = service.buscarProductosPorNombre(texto);
                        if (resultados.isEmpty()) {
                            System.out.println("Sin coincidencias.");
                        } else {
                            resultados.forEach(System.out::println);
                        }
                    }
                    case 6 -> {
                        System.out.print("DNI (8 dígitos): ");
                        String dni = sc.nextLine();
                        System.out.print("Nombre completo: ");
                        String nombre = sc.nextLine();
                        System.out.print("Tipo (REGULAR / VIP): ");
                        String tipo = sc.nextLine();

                        Cliente c = service.registrarCliente(dni, nombre, tipo);
                        System.out.println("Cliente registrado: " + c);
                    }
                    case 7 -> {
                        System.out.println("--- Clientes disponibles ---");
                        service.listarClientes().forEach(System.out::println);
                        System.out.print("ID del Cliente: ");
                        int idCliente = Integer.parseInt(sc.nextLine());

                        System.out.print("Código del Producto: ");
                        String codProd = sc.nextLine();
                        System.out.print("Cantidad: ");
                        int cantidad = Integer.parseInt(sc.nextLine());

                        Venta venta = service.registrarVenta(idCliente, codProd, cantidad);
                        System.out.println("Venta registrada exitosamente:\n" + venta);
                    }
                    case 8 -> {
                        List<Venta> ventas = service.listarVentas();
                        if (ventas.isEmpty()) {
                            System.out.println("No existen ventas registradas.");
                        } else {
                            ventas.forEach(System.out::println);
                        }
                    }
                    case 0 -> System.out.println("Cerrando conexión JPA y saliendo...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);

        JpaUtil.cerrar();
        sc.close();
    }
}