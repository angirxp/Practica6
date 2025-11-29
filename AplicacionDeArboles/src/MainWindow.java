import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private final BinarySearchTree tree;
    private final JTextArea displayArea;
    private final JTextField tfClave, tfDescripcion, tfInventario, tfCosto, tfPrecio;

    public MainWindow() {
        super("Gestión de Productos - Árbol");
        this.tree = Main.getArbolProductos();

        setLayout(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollText = new JScrollPane(displayArea);

        // Panel de visualización del árbol con scroll
        TreePanel treePanel = new TreePanel();
        treePanel.setTree(tree);
        JScrollPane scrollTree = new JScrollPane(treePanel);
        scrollTree.getVerticalScrollBar().setUnitIncrement(16);
        scrollTree.getHorizontalScrollBar().setUnitIncrement(16);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollTree, scrollText);
        split.setResizeWeight(0.6);
        add(split, BorderLayout.CENTER);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        right.add(new JLabel("Clave:"));
        tfClave = new JTextField();
        right.add(tfClave);

        right.add(new JLabel("Descripción:"));
        tfDescripcion = new JTextField();
        right.add(tfDescripcion);

        right.add(new JLabel("Inventario:"));
        tfInventario = new JTextField();
        right.add(tfInventario);

        right.add(new JLabel("Costo unitario:"));
        tfCosto = new JTextField();
        right.add(tfCosto);

        right.add(new JLabel("Precio de venta:"));
        tfPrecio = new JTextField();
        right.add(tfPrecio);

        right.add(Box.createRigidArea(new Dimension(0,10)));

        JPanel botones = new JPanel(new GridLayout(0,1,4,4));

        JButton btnInsertar = new JButton("Insertar");
        btnInsertar.addActionListener(e -> insertarProducto());
        botones.add(btnInsertar);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscarProducto());
        botones.add(btnBuscar);

        JButton btnVender = new JButton("Vender");
        btnVender.addActionListener(e -> venderProducto());
        botones.add(btnVender);

        JButton btnComprar = new JButton("Comprar");
        btnComprar.addActionListener(e -> comprarProducto());
        botones.add(btnComprar);

        JButton btnInversion = new JButton("Mostrar inversión");
        btnInversion.addActionListener(e -> mostrarInversion());
        botones.add(btnInversion);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarDatos());
        botones.add(btnGuardar);

        JButton btnRefrescar = new JButton("Refrescar lista");
        btnRefrescar.addActionListener(e -> refreshDisplay());
        botones.add(btnRefrescar);

        right.add(botones);

        add(right, BorderLayout.EAST);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900,600);
        setLocationRelativeTo(null);
        setVisible(true);

        refreshDisplay();
    }

    private void insertarProducto() {
        try {
            int clave = Integer.parseInt(tfClave.getText().trim());
            if (tree.search(clave) != null) {
                JOptionPane.showMessageDialog(this, "Ya existe un producto con esa clave.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String descripcion = tfDescripcion.getText().trim();
            int inventario = Integer.parseInt(tfInventario.getText().trim());
            double costo = Double.parseDouble(tfCosto.getText().trim());
            double precio = Double.parseDouble(tfPrecio.getText().trim());

            if (precio <= costo) {
                JOptionPane.showMessageDialog(this, "El precio de venta debe ser mayor al costo.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Producto p = new Producto(clave, descripcion, inventario, costo, precio);
            tree.insert(clave, p);
            JOptionPane.showMessageDialog(this, "Producto insertado.");
            refreshDisplay();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Revisa los campos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarProducto() {
        try {
            int clave = Integer.parseInt(tfClave.getText().trim());
            Producto p = tree.search(clave);
            if (p != null) {
                JOptionPane.showMessageDialog(this, p.toString(), "Producto encontrado", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Producto no encontrado.", "Buscar", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una clave válida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void venderProducto() {
        try {
            int clave = Integer.parseInt(tfClave.getText().trim());
            Producto p = tree.search(clave);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String s = JOptionPane.showInputDialog(this, "Cantidad a vender:");
            if (s == null) return;
            int cantidad = Integer.parseInt(s.trim());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a cero.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (cantidad > p.getInventario()) {
                JOptionPane.showMessageDialog(this, "No hay suficiente inventario.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            p.setInventario(p.getInventario() - cantidad);
            double total = cantidad * p.getPrecioVenta();
            JOptionPane.showMessageDialog(this, String.format("Venta realizada. Total: $%.2f", total));
            refreshDisplay();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Entrada inválida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void comprarProducto() {
        try {
            int clave = Integer.parseInt(tfClave.getText().trim());
            Producto p = tree.search(clave);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String s = JOptionPane.showInputDialog(this, "Cantidad a comprar:");
            if (s == null) return;
            int cantidad = Integer.parseInt(s.trim());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a cero.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            p.setInventario(p.getInventario() + cantidad);
            double costoTotal = cantidad * p.getCostoUnitario();
            JOptionPane.showMessageDialog(this, String.format("Compra realizada. Costo: $%.2f", costoTotal));
            refreshDisplay();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Entrada inválida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarInversion() {
        double inversion = tree.calcularInversion();
        JOptionPane.showMessageDialog(this, String.format("Inversión total: $%.2f", inversion), "Inversión", JOptionPane.INFORMATION_MESSAGE);
    }

    private void guardarDatos() {
        try {
            Main.guardarDatosEnArchivo();
            JOptionPane.showMessageDialog(this, "Datos guardados en disco.");
        } catch (NullPointerException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshDisplay() {
        displayArea.setText(tree.inOrderString());
        // Actualizar panel del árbol si existe
        for (Component c : getContentPane().getComponents()) {
            if (c instanceof JSplitPane sp) {
                Component left = sp.getLeftComponent();
                if (left instanceof JScrollPane scroll) {
                    Component view = scroll.getViewport().getView();
                    if (view instanceof TreePanel treePanel) {
                        treePanel.setTree(tree);
                        view.revalidate();
                        view.repaint();
                    }
                }
            }
        }
    }
}
