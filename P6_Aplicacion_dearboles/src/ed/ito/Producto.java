package ed.ito;

import java.io.Serializable;

//Implementamos Comparable para que el Arbol sepa ordenar por 'clave'
public class Producto implements Comparable<Producto>, Serializable {
 private int clave;
 private String descripcion;
 private int inventario;
 private double costoUnitario;
 private double precioVenta;


 public Producto(int clave) {
     this.clave = clave;
 }

 public Producto(int clave, String descripcion, int inventario, double costoUnitario, double precioVenta) {
     this.clave = clave;
     this.descripcion = descripcion;
     this.inventario = inventario;
     this.costoUnitario = costoUnitario;
     this.precioVenta = precioVenta;
 }


 public int getClave() { return clave; }
 public int getInventario() { return inventario; }
 public void setInventario(int inventario) { this.inventario = inventario; }
 public double getCostoUnitario() { return costoUnitario; }
 public double getPrecioVenta() { return precioVenta; }


 public int compareTo(Producto o) {
     
     return Integer.compare(this.clave, o.clave);
 }

 @Override
 public String toString() {
     return "ID: " + clave + " | " + descripcion + 
            " | Stock: " + inventario + 
            " | Costo: $" + costoUnitario + 
            " | Precio: $" + precioVenta;
 }
}
