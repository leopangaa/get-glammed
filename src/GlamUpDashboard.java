import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class GlamUpDashboard extends JFrame {

    private JPanel productListPanel;

    public GlamUpDashboard() {
        setTitle("GlamUp - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(Color.WHITE);
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo.png"));
        Image logoImg = logoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(logoImg), SwingConstants.CENTER);

        JButton dashboardBtn = createSidebarButton("Dashboard", "🏠");

        sidebar.add(logo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));
        sidebar.add(dashboardBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));

        add(sidebar, BorderLayout.WEST);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setLayout(new BorderLayout(10, 10));

        productListPanel = new JPanel();
        productListPanel.setLayout(new BoxLayout(productListPanel, BoxLayout.Y_AXIS));

        refreshProductList();
        mainPanel.add(new JScrollPane(productListPanel), BorderLayout.CENTER);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JPanel inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new BoxLayout(inventoryPanel, BoxLayout.Y_AXIS));
        inventoryPanel.setOpaque(false);
        inventoryPanel.setBorder(new EmptyBorder(20, 30, 30, 30));

        JLabel invTitle = new JLabel("Inventory Management", SwingConstants.CENTER);
        invTitle.setFont(new Font("Arial", Font.BOLD, 20));
        invTitle.setForeground(new Color(199, 21, 133));
        invTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        invTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Color.WHITE);

        JButton addBtn = new JButton("Add Product");
        addBtn.setBackground(new Color(255, 105, 180));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setFont(new Font("Arial", Font.BOLD, 14));
        addBtn.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));
        addBtn.setPreferredSize(new Dimension(150, 36));

        JButton removeBtn = new JButton("Remove Product");
        removeBtn.setBackground(new Color(255, 182, 193));
        removeBtn.setForeground(Color.WHITE);
        removeBtn.setFocusPainted(false);
        removeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        removeBtn.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));
        removeBtn.setPreferredSize(new Dimension(170, 36));

        buttonPanel.add(addBtn);
        buttonPanel.add(removeBtn);

        DefaultTableModel tableModel = new DefaultTableModel(new String[] { "ID", "Name", "Description", "Price" }, 0);
        JTable table = new JTable(tableModel);
        table.setBackground(Color.WHITE);
        table.setForeground(Color.DARK_GRAY);
        table.setGridColor(new Color(255, 192, 203));
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 15));
        table.setSelectionBackground(new Color(255, 228, 237));
        table.setSelectionForeground(Color.BLACK);

        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(255, 182, 193));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 16));
        header.setReorderingAllowed(false);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createLineBorder(new Color(255, 182, 193), 2, true));
        tableScroll.setPreferredSize(new Dimension(900, 150));

        for (ProductManager.Product p : ProductManager.products) {
            tableModel.addRow(new Object[] { p.id, p.name, p.description, "₱" + p.price });
        }
        refreshProductList(tableModel);

        inventoryPanel.add(invTitle);
        inventoryPanel.add(tableScroll);
        inventoryPanel.add(Box.createRigidArea(new Dimension(0, 18)));
        inventoryPanel.add(buttonPanel);

        mainPanel.add(inventoryPanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            JPanel addPanel = new JPanel(new GridLayout(3, 2, 10, 10));

            addPanel.setBackground(new Color(255, 250, 250));
            for (Component c : addPanel.getComponents()) {
                if (c instanceof JLabel) {
                    c.setFont(new Font("Arial", Font.BOLD, 12));
                    c.setForeground(new Color(199, 21, 133));
                } else if (c instanceof JTextField) {
                    c.setBackground(new Color(255, 240, 245));
                    ((JTextField) c).setBorder(BorderFactory.createLineBorder(new Color(255, 182, 193), 1));
                }
            }

            JTextField nameField = new JTextField(15);
            JTextField descField = new JTextField(15);
            JTextField priceField = new JTextField(15);

            addPanel.add(new JLabel("Name:"));
            addPanel.add(nameField);

            addPanel.add(new JLabel("Description:"));
            addPanel.add(descField);

            addPanel.add(new JLabel("Price:"));
            addPanel.add(priceField);

            int result = JOptionPane.showConfirmDialog(
                    null,
                    addPanel,
                    "Add New Product",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    String id = "P" + (ProductManager.products.size() + 1);
                    String name = nameField.getText();
                    String desc = descField.getText();
                    double price = Double.parseDouble(priceField.getText());

                    ProductManager.Product newProduct = new ProductManager.Product(id, name, desc, price);
                    ProductManager.addProduct(newProduct);

                    tableModel.addRow(new Object[] {
                            newProduct.id,
                            newProduct.name,
                            newProduct.description,
                            "₱" + newProduct.price
                    });

                    JOptionPane.showMessageDialog(null, "✅ Product added successfully!");
                } catch (NumberFormatException ex1) {
                    JOptionPane.showMessageDialog(null, "❌ Invalid price. Please enter a number.");
                }
            }
        });

        removeBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                ProductManager.Product p = ProductManager.products.get(selectedRow);
                ProductManager.removeProduct(p);

                tableModel.removeRow(selectedRow);
            }

            JOptionPane.showMessageDialog(this, "Product removed successfully!");
        });

        setVisible(true);
    }

    private JButton createSidebarButton(String text, String icon) {
        JButton btn = new JButton(icon + "  " + text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void refreshProductList() {
        productListPanel.removeAll();

        for (ProductManager.Product p : ProductManager.products) {
            JPanel row = new JPanel(new BorderLayout());
            row.add(new JLabel(p.name + " - ₱" + p.price), BorderLayout.WEST);

            JButton removeBtn = new JButton("Remove");
            removeBtn.addActionListener(e -> {
                ProductManager.removeProduct(p);
                refreshProductList();
            });
            row.add(removeBtn, BorderLayout.EAST);

            productListPanel.add(row);
        }

        productListPanel.revalidate();
        productListPanel.repaint();
    }

    private void refreshProductList(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        for (ProductManager.Product p : ProductManager.products) {
            tableModel.addRow(new Object[] { p.id, p.name, p.description, p.price });
        }
    }

}
