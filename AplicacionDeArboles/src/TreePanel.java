import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class TreePanel extends JPanel {
    private BinarySearchTree tree;
    private final HashMap<TreeNode, Point> nodePositions;
    private final int nodeRadius = 35;
    private final int vGap = 80;
    private final int hGap = 60;

    public TreePanel() {
        this.nodePositions = new HashMap<>();
        setBackground(Color.WHITE);
    }

    public void setTree(BinarySearchTree tree) {
        this.tree = tree;
        recompute();
        repaint();
    }

    public void recompute() {
        nodePositions.clear();
        if (tree == null || tree.getRoot() == null) return;
        // Assign x positions based on in-order index
        Counter xCounter = new Counter();
        computePositions(tree.getRoot(), 0, xCounter);
    }

    private void computePositions(TreeNode node, int depth, Counter xCounter) {
        if (node == null) return;
        computePositions(node.getLeft(), depth + 1, xCounter);
        int x = xCounter.next() * hGap + nodeRadius + 20;
        int y = depth * vGap + nodeRadius + 30;
        nodePositions.put(node, new Point(x, y));
        computePositions(node.getRight(), depth + 1, xCounter);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (tree == null || tree.getRoot() == null) return;

        // Draw edges first
        for (TreeNode node : nodePositions.keySet()) {
            Point p = nodePositions.get(node);
            if (node.getLeft() != null && nodePositions.containsKey(node.getLeft())) {
                Point c = nodePositions.get(node.getLeft());
                g2.setColor(Color.GRAY);
                g2.drawLine(p.x, p.y, c.x, c.y);
            }
            if (node.getRight() != null && nodePositions.containsKey(node.getRight())) {
                Point c = nodePositions.get(node.getRight());
                g2.setColor(Color.GRAY);
                g2.drawLine(p.x, p.y, c.x, c.y);
            }
        }

        // Draw nodes
        for (TreeNode node : nodePositions.keySet()) {
            Point p = nodePositions.get(node);
            int x = p.x - nodeRadius / 2;
            int y = p.y - nodeRadius / 2;
            g2.setColor(new Color(135, 206, 235));
            g2.fillOval(x, y, nodeRadius, nodeRadius);
            g2.setColor(Color.BLACK);
            g2.drawOval(x, y, nodeRadius, nodeRadius);
            String text = String.valueOf(node.getClave());
            FontMetrics fm = g2.getFontMetrics();
            int tx = p.x - fm.stringWidth(text) / 2;
            int ty = p.y + fm.getAscent() / 2 - 2;
            g2.drawString(text, tx, ty);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        // Calculate width and height based on assigned positions
        int width = 500;
        int height = 400;
        for (Point p : nodePositions.values()) {
            width = Math.max(width, p.x + nodeRadius + 40);
            height = Math.max(height, p.y + nodeRadius + 40);
        }
        return new Dimension(width, height);
    }

    // Simple counter wrapper
    private static class Counter {
        private int val = 0;
        public int next() { return val++; }
    }
}
