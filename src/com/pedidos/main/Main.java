
package com.pedidos.main;
import com.pedidos.controller.PedidoController;
import com.pedidos.model.ItemPedido;
import com.pedidos.model.Pedido;
import java.util.Scanner;
public class Main {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PedidoController controller = new PedidoController();
        controller.inicializarCatalogo();

        Pedido pedidoActual = null;
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n==========================================");
            System.out.println("   SISTEMA DE GESTION DE PEDIDOS Y PAGOS");
            System.out.println("==========================================");
            System.out.println("Pedido activo: " + (pedidoActual != null ? pedidoActual.obtenerDescripcion() : "Ninguno"));
            System.out.println("1. Ver catalogo de productos");
            System.out.println("2. Crear nuevo pedido");
            System.out.println("3. Agregar producto al pedido actual");
            System.out.println("4. Calcular monto con descuento/envio y pagar");
            System.out.println("5. Enviar pedido");
            System.out.println("6. Cancelar pedido");
            System.out.println("7. Ejecutar demostracion rapida automatica");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());

                switch (opcion) {
                    case 1:
                        controller.mostrarCatalogo();
                        break;

                    case 2:
                        System.out.print("ID del pedido (ej. P001): ");
                        String id = sc.nextLine().trim();
                        System.out.print("Nombre del cliente: ");
                        String cliente = sc.nextLine().trim();
                        pedidoActual = controller.crearPedido(id, cliente);
                        System.out.println("Pedido creado: " + pedidoActual.obtenerDescripcion());
                        break;

                    case 3:
                        if (pedidoActual == null) {
                            System.out.println("Primero crea un pedido (opción 2).");
                            break;
                        }
                        controller.mostrarCatalogo();
                        System.out.print("Ingresa código del catálogo (1-4) o 'M' para manual: ");
                        String cod = sc.nextLine().trim();
                        String nombreProd;
                        double precioUnit;

                        if (cod.equalsIgnoreCase("M")) {
                            System.out.print("Nombre del producto: ");
                            nombreProd = sc.nextLine().trim();
                            System.out.print("Precio unitario (S/): ");
                            precioUnit = Double.parseDouble(sc.nextLine().trim());
                        } else {
                            ItemPedido base = controller.obtenerProductoCatalogo(cod);
                            if (base == null) {
                                System.out.println("Código de catálogo no válido.");
                                break;
                            }
                            nombreProd = base.getProducto();
                            precioUnit = base.getPrecioUnitario();
                        }

                        System.out.print("Cantidad: ");
                        int cant = Integer.parseInt(sc.nextLine().trim());
                        controller.agregarProducto(pedidoActual.getId(), nombreProd, cant, precioUnit);
                        System.out.printf("Agregado. Subtotal base actual: S/ %.2f%n", pedidoActual.calcularTotal());
                        break;

                    case 4:
                        if (pedidoActual == null) {
                            System.out.println("Primero crea un pedido (opción 2).");
                            break;
                        }
                        System.out.print("Descuento en % (ej. 10 para 10%, 0 si no aplica): ");
                        double descPct = Double.parseDouble(sc.nextLine().trim()) / 100.0;
                        System.out.print("Costo de envío en S/ (ej. 15, 0 si no aplica): ");
                        double envio = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Método de pago (TARJETA / YAPE / PLIN / TRANSFERENCIA): ");
                        String metodo = sc.nextLine().trim();
                        controller.procesarPagoPedido(pedidoActual.getId(), metodo, descPct, envio);
                        break;

                    case 5:
                        if (pedidoActual == null) {
                            System.out.println("Primero crea un pedido (opción 2).");
                            break;
                        }
                        controller.enviarPedido(pedidoActual.getId());
                        break;

                    case 6:
                        if (pedidoActual == null) {
                            System.out.println("Primero crea un pedido (opción 2).");
                            break;
                        }
                        controller.cancelarPedido(pedidoActual.getId());
                        break;

                    case 7:
                        ejecutarDemoRapida(controller);
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: ingresa un número válido.");
            } catch (IllegalStateException | IllegalArgumentException e) {
                System.out.println("Validación del sistema: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static void ejecutarDemoRapida(PedidoController controller) {
        System.out.println("\n=== DEMO RAPIDA ===");
        Pedido p1 = controller.crearPedido("P100", "Ana Torres");
        controller.agregarProducto("P100", "Teclado Mecánico", 1, 250.00);
        controller.agregarProducto("P100", "Mouse Inalámbrico", 2, 75.00);
        System.out.printf("Subtotal base: S/ %.2f%n", p1.calcularTotal());
        controller.procesarPagoPedido("P100", "YAPE", 0.10, 15.00);
        controller.enviarPedido("P100");
        try {
            controller.cancelarPedido("P100");
        } catch (IllegalStateException e) {
            System.out.println("Bloqueo State: " + e.getMessage());
        }
    }
}
