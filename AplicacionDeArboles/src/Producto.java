public class Producto {
    private int clave;
    private String descripcion;
    private int inventario;
    private double costoUnitario;
    private double precioVenta;

    public Producto(int clave, String descripcion, int inventario, double costoUnitario, double precioVenta) {
        this.clave = clave;
        this.descripcion = descripcion;
        this.inventario = inventario;
        this.costoUnitario = costoUnitario;
        this.precioVenta = precioVenta;
    }

    // Getters y Setters
    public int getClave() { return clave; }
    public void setClave(int clave) { this.clave = clave; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public int getInventario() { return inventario; }
    public void setInventario(int inventario) { this.inventario = inventario; }
    
    public double getCostoUnitario() { return costoUnitario; }
    public void setCostoUnitario(double costoUnitario) { this.costoUnitario = costoUnitario; }
    
    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    @Override
    public String toString() {
        return String.format("Clave: %d | Descripción: %s | Inventario: %d | Costo: $%.2f | Precio: $%.2f",
                clave, descripcion, inventario, costoUnitario, precioVenta);
    }
}