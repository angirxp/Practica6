public class TreeNode {
    private int clave;
    private Producto producto;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(int clave, Producto producto) {
        this.clave = clave;
        this.producto = producto;
        this.left = null;
        this.right = null;
    }

    // Getters y Setters
    public int getClave() { return clave; }
    public void setClave(int clave) { this.clave = clave; }
    
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    
    public TreeNode getLeft() { return left; }
    public void setLeft(TreeNode left) { this.left = left; }
    
    public TreeNode getRight() { return right; }
    public void setRight(TreeNode right) { this.right = right; }
}