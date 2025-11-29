public class BinarySearchTree {
    private TreeNode root;

    public BinarySearchTree() {
        this.root = null;
    }

    // Insertar producto
    public void insert(int clave, Producto producto) {
        root = insertRec(root, clave, producto);
    }

    private TreeNode insertRec(TreeNode root, int clave, Producto producto) {
        if (root == null) {
            root = new TreeNode(clave, producto);
            return root;
        }

        if (clave < root.getClave()) {
            root.setLeft(insertRec(root.getLeft(), clave, producto));
        } else if (clave > root.getClave()) {
            root.setRight(insertRec(root.getRight(), clave, producto));
        }

        return root;
    }

    // Buscar producto por clave
    public Producto search(int clave) {
        return searchRec(root, clave);
    }

    private Producto searchRec(TreeNode root, int clave) {
        if (root == null || root.getClave() == clave) {
            return (root != null) ? root.getProducto() : null;
        }

        if (clave < root.getClave()) {
            return searchRec(root.getLeft(), clave);
        } else {
            return searchRec(root.getRight(), clave);
        }
    }

    // Recorrido in-order para imprimir
    public void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(TreeNode root) {
        if (root != null) {
            inOrderRec(root.getLeft());
            System.out.println(root.getProducto());
            inOrderRec(root.getRight());
        }
    }

    // Calcular inversión total
    public double calcularInversion() {
        return calcularInversionRec(root);
    }

    private double calcularInversionRec(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        Producto p = root.getProducto();
        double inversionNodo = p.getInventario() * p.getCostoUnitario();
        
        return inversionNodo + calcularInversionRec(root.getLeft()) + calcularInversionRec(root.getRight());
    }

    public TreeNode getRoot() {
        return root;
    }

    // Devuelve el recorrido in-order como String (para UI)
    public String inOrderString() {
        StringBuilder sb = new StringBuilder();
        inOrderStringRec(root, sb);
        return sb.toString();
    }

    private void inOrderStringRec(TreeNode nodo, StringBuilder sb) {
        if (nodo != null) {
            inOrderStringRec(nodo.getLeft(), sb);
            sb.append(nodo.getProducto().toString()).append("\n");
            inOrderStringRec(nodo.getRight(), sb);
        }
    }
}