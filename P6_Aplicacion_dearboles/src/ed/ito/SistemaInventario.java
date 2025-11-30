package ed.ito;

import ito.ed.arboles.Arbol; 
import ito.ed.arboles.Nodo;  
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class SistemaInventario {


    static Arbol<Producto> arbolProductos = new Arbol<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
     
        cargarDatosDesdeArchivo("productos.csv");

        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE INVENTARIO ---");
            System.out.println("1. Agregar nuevo producto");
            System.out.println("2. Buscar producto por clave");
            System.out.println("3. Realizar Venta");
            System.out.println("4. Realizar Compra (Reabastecer)");
            System.out.println("5. Imprimir Inversión Total de la Empresa");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1: agregarProducto(); break;     // [cite: 15]
                case 2: buscarProducto(); break;      // [cite: 16]
                case 3: realizarVenta(); break;       // [cite: 17]
                case 4: realizarCompra(); break;      // [cite: 18]
                case 5: mostrarInversionTotal(); break; // [cite: 19]
                case 6: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 6);
    }


    private static void cargarDatosDesdeArchivo(String archivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(","); 
                if(datos.length >= 5) {
                    Producto p = new Producto(
                        Integer.parseInt(datos[0]), // Clave
                        datos[1],                   // Descripción
                        Integer.parseInt(datos[2]), // Inventario
                        Double.parseDouble(datos[3]), // Costo
                        Double.parseDouble(datos[4])  // Precio Venta
                    );
                    arbolProductos.add(p); 
                }
            }
            System.out.println("Datos cargados correctamente.");
        } catch (IOException e) {
            System.out.println("No se encontró archivo inicial, iniciando árbol vacío.");
        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }

    private static void agregarProducto() {
        System.out.print("Ingrese Clave del producto (Único): ");
        int clave = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Descripción: ");
        String desc = scanner.nextLine();
        System.out.print("Inventario inicial: ");
        int inv = scanner.nextInt();
        System.out.print("Costo unitario: ");
        double costo = scanner.nextDouble();
        System.out.print("Precio de venta (debe ser mayor al costo): ");
        double precio = scanner.nextDouble();

        if (precio <= costo) {
            System.out.println("Error: El precio debe ser mayor al costo.");
            return;
        }

        Producto nuevo = new Producto(clave, desc, inv, costo, precio);
        

        try {
            arbolProductos.add(nuevo); 
            System.out.println("Producto agregado al árbol.");
        } catch (Exception e) {
            System.out.println("Error al agregar: " + e.getMessage());
        }
    }

    private static void buscarProducto() {
        System.out.print("Ingrese la clave a buscar: ");
        int clave = scanner.nextInt();
      
        Producto resultado = buscarEnArbol(clave); 
        
        if (resultado != null) {
            System.out.println("--- Producto Encontrado ---");
            System.out.println(resultado.toString());
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private static void realizarVenta() {
        System.out.print("Clave del producto a vender: ");
        int clave = scanner.nextInt();
        Producto p = buscarEnArbol(clave);

        if (p != null) {
            System.out.println("Stock actual: " + p.getInventario());
            System.out.print("Cantidad a vender: ");
            int cantidad = scanner.nextInt();

            if (cantidad <= p.getInventario()) {
                p.setInventario(p.getInventario() - cantidad);
                double totalPagar = cantidad * p.getPrecioVenta();
                System.out.println("Venta exitosa. Total a pagar: $" + totalPagar);
                System.out.println("Nuevo stock: " + p.getInventario());
            } else {
                System.out.println("Error: Stock insuficiente.");
            }
        } else {
            System.out.println("Producto no existe.");
        }
    }

    private static void realizarCompra() {
        System.out.print("Clave del producto a reabastecer: ");
        int clave = scanner.nextInt();
        Producto p = buscarEnArbol(clave);

        if (p != null) {
            System.out.print("Cantidad a comprar (agregar al inventario): ");
            int cantidad = scanner.nextInt();
            if(cantidad > 0) {
                p.setInventario(p.getInventario() + cantidad);
                System.out.println("Compra registrada. Nuevo stock: " + p.getInventario());
            } else {
                System.out.println("Cantidad inválida.");
            }
        } else {
            System.out.println("Producto no existe.");
        }
    }

    private static void mostrarInversionTotal() {
        
        double total = calcularSumaRecursiva(arbolProductos.getRaiz()); 
        System.out.println("Inversión Total en el Almacén: $" + total);
    }

   
    private static double calcularSumaRecursiva(Nodo<Producto> nodo) {
        if (nodo == null) return 0;
        
        Producto p = nodo.getItem(); 
        double valorNodo = p.getInventario() * p.getCostoUnitario();
        
        return valorNodo + 
               calcularSumaRecursiva(nodo.getIzquierdo()) + 
               calcularSumaRecursiva(nodo.getDerecho());    
    }

  
    private static Producto buscarEnArbol(int clave) {
        try {
            
            return arbolProductos.contains(new Producto(clave));
        } catch (Exception e) {
            return null;
        }
    }
}
