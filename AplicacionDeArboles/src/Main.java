import java.io.*;
import javax.swing.SwingUtilities;

public class Main {
    private static final BinarySearchTree arbolProductos = new BinarySearchTree();
    private static final String ARCHIVO_CSV = "productos.csv";
    public static void main(String[] args) {
        // Cargar datos y lanzar la interfaz gráfica
        cargarDatosDesdeArchivo();
        SwingUtilities.invokeLater(() -> new MainWindow());
    }

    private static void cargarDatosDesdeArchivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_CSV))) {
            String linea;
            boolean primeraLinea = true;
            
            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue; // Saltar encabezados
                }
                
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    int clave = Integer.parseInt(datos[0].trim());
                    String descripcion = datos[1].trim();
                    int inventario = Integer.parseInt(datos[2].trim());
                    double costo = Double.parseDouble(datos[3].trim());
                    double precio = Double.parseDouble(datos[4].trim());
                    
                    Producto producto = new Producto(clave, descripcion, inventario, costo, precio);
                    arbolProductos.insert(clave, producto);
                }
            }
            System.out.println("Datos cargados exitosamente desde " + ARCHIVO_CSV);
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado. Se creará uno nuevo al guardar.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public static void guardarDatosEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_CSV))) {
            pw.println("Clave,Descripcion,Inventario,Costo,Precio");
            guardarRecursivo(arbolProductos.getRoot(), pw);
            System.out.println("Datos guardados exitosamente en " + ARCHIVO_CSV);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // Exponer el árbol para la GUI
    public static BinarySearchTree getArbolProductos() {
        return arbolProductos;
    }

    private static void guardarRecursivo(TreeNode nodo, PrintWriter pw) {
        if (nodo != null) {
            guardarRecursivo(nodo.getLeft(), pw);
            
            Producto p = nodo.getProducto();
            pw.printf("%d,%s,%d,%.2f,%.2f\n", 
                     p.getClave(), p.getDescripcion(), p.getInventario(), 
                     p.getCostoUnitario(), p.getPrecioVenta());
            
            guardarRecursivo(nodo.getRight(), pw);
        }
    }

}