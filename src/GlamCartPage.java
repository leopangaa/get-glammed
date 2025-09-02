import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class GlamCartPage extends JFrame {

    private JLabel subtotalPrice;
    private double subtotal = 0;
    private CartItem[] cartItems;

    public GlamCartPage(CartItem[] products) {
        setTitle("Your Cart");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cartItems = GlamMakeupPage.cart.toArray(new CartItem[0]);

        JPanel bgPanel = new JPanel(new BorderLayout());
        bgPanel.setBackground(new Color(254, 230, 235));
        setContentPane(bgPanel);

        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(254, 230, 235));
        navBar.setBorder(new EmptyBorder(15, 20, 15, 20));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        backBtn.setForeground(Color.BLACK);
        backBtn.setFocusPainted(false);
        backBtn.setBorder(BorderFactory.createLineBorder(Color.PINK, 1, true));
        backBtn.setBackground(UIManager.getColor("Button.background"));
        backBtn.addActionListener(e -> {
            this.dispose();
            new GlamMakeupPage().setVisible(true);
        });
        navBar.add(backBtn, BorderLayout.WEST);

        bgPanel.add(navBar, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(254, 230, 235));
        mainPanel.setBorder(new EmptyBorder(28, 40, 28, 40)); // More padding for a cleaner look

        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo.png"));
        Image logoImg = logoIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(logoImg), SwingConstants.CENTER);

        JLabel titleLabel = new JLabel("Get Glammed");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.BLACK);

        JPanel topLogoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        topLogoPanel.setBackground(new Color(254, 230, 235));
        topLogoPanel.add(logo);
        topLogoPanel.add(titleLabel);

        mainPanel.add(topLogoPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        JLabel cartTitle = new JLabel("Your Cart", SwingConstants.CENTER);
        cartTitle.setFont(new Font("Arial", Font.BOLD, 28));
        cartTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(cartTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        for (CartItem item : cartItems) {
            JPanel productCard = createProductCard(item);
            mainPanel.add(productCard);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 14)));
        }

        JPanel subtotalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        subtotalPanel.setBackground(new Color(254, 230, 235));
        subtotalPrice = new JLabel("₱0.00");
        subtotalPrice.setFont(new Font("Arial", Font.BOLD, 20));
        subtotalPrice.setForeground(new Color(0, 128, 0));
        subtotalPanel.add(new JLabel("Subtotal: "));
        subtotalPanel.add(subtotalPrice);
        mainPanel.add(subtotalPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton checkoutButton = new JButton("Proceed to Checkout");
        checkoutButton.setBackground(new Color(233, 54, 112));
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.setFont(new Font("Arial", Font.BOLD, 18));
        checkoutButton.setFocusPainted(false);
        checkoutButton.setBorder(new EmptyBorder(12, 40, 12, 40));

        checkoutButton.addActionListener(e -> {
            java.util.ArrayList<CartItem> itemsList = new java.util.ArrayList<>();
            for (CartItem item : cartItems) {
                itemsList.add(item);
            }
            new GlamUpPayment(itemsList).setVisible(true);
            dispose();
        });

        bgPanel.add(checkoutButton, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        bgPanel.add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createProductCard(CartItem item) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        card.setMaximumSize(new Dimension(900, 160));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        infoPanel.add(new JLabel("ID: " + item.id));
        JLabel nameLabel = new JLabel(item.name);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        infoPanel.add(nameLabel);
        JLabel descLabel = new JLabel("<html><div style='width:400px;'>" + item.desc + "</div></html>");
        descLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        infoPanel.add(descLabel);
        JLabel priceLabel = new JLabel(item.priceStr);
        priceLabel.setForeground(new Color(0, 128, 0));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 15));
        infoPanel.add(priceLabel);

        card.add(infoPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 30));
        controlPanel.setBackground(Color.WHITE);

        JButton decBtn = new JButton("-");
        JButton incBtn = new JButton("+");
        JTextField qtyField = new JTextField(String.valueOf(item.quantity), 2);
        qtyField.setHorizontalAlignment(JTextField.CENTER);

        decBtn.setFont(new Font("Arial", Font.BOLD, 16));
        incBtn.setFont(new Font("Arial", Font.BOLD, 16));
        qtyField.setFont(new Font("Arial", Font.PLAIN, 16));
        decBtn.setPreferredSize(new Dimension(40, 32));
        incBtn.setPreferredSize(new Dimension(40, 32));
        qtyField.setPreferredSize(new Dimension(40, 32));

        decBtn.addActionListener(e -> {
            item.quantity--;
            qtyField.setText(String.valueOf(item.quantity));
            recalcSubtotal();
            if (item.quantity <= 0) {
                GlamMakeupPage.cart.remove(item);
                dispose();
                new GlamCartPage(GlamMakeupPage.cart.toArray(new CartItem[0])).setVisible(true);
            }
        });
        incBtn.addActionListener(e -> {
            item.quantity++;
            qtyField.setText(String.valueOf(item.quantity));
            recalcSubtotal();
        });
        qtyField.addActionListener(e -> {
            try {
                item.quantity = Integer.parseInt(qtyField.getText());
            } catch (Exception ex) {
                qtyField.setText(String.valueOf(item.quantity));
            }
            recalcSubtotal();
        });

        JCheckBox selectItem = new JCheckBox("Select");
        selectItem.setFont(new Font("Arial", Font.PLAIN, 14));
        selectItem.addActionListener(e -> {
            item.selected = selectItem.isSelected();
            recalcSubtotal();
        });

        controlPanel.add(decBtn);
        controlPanel.add(qtyField);
        controlPanel.add(incBtn);
        controlPanel.add(selectItem);
        card.add(controlPanel, BorderLayout.EAST);

        return card;
    }

    private void recalcSubtotal() {
        subtotal = 0;
        for (CartItem item : cartItems) {
            if (item.selected)
                subtotal += item.getPrice() * item.quantity;
        }
        subtotalPrice.setText(String.format("₱%.2f", subtotal));
    }

    public static class CartItem {
        public String id, name, desc, priceStr;
        public int quantity = 1;
        public boolean selected = false;

        public CartItem(String id, String name, String desc, String priceStr) {
            this.id = id;
            this.name = name;
            this.desc = desc;
            this.priceStr = priceStr;
        }

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getDescription() {
            return this.desc;
        }

        public double getPrice() {
            return Double.parseDouble(priceStr.replace("₱", ""));
        }

    }

    public void refreshCart() {
        cartItems = GlamMakeupPage.cart.toArray(new CartItem[0]);

        subtotalPrice.removeAll();

        double total = 0.0;

        for (CartItem ci : cartItems) {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
            row.setOpaque(false);

            JLabel name = new JLabel(ci.getName());
            JLabel price = new JLabel("₱" + String.format("%.2f", ci.getPrice()));
            row.add(name);
            row.add(Box.createHorizontalStrut(12));
            row.add(price);

            JButton removeBtn = new JButton("Remove");
            removeBtn.addActionListener(e -> {
                GlamMakeupPage.cart.removeIf(x -> x.getId().equals(ci.getId()));
                refreshCart();

                try {
                    if (GlamMakeupPage.cartButton != null) {
                        GlamMakeupPage.cartButton.setText("Cart (" + GlamMakeupPage.cart.size() + ")");
                    }
                } catch (Exception ignore) {
                }
            });
            row.add(Box.createHorizontalStrut(8));
            row.add(removeBtn);

            subtotalPrice.add(row);
            total += ci.getPrice();
        }

        subtotalPrice.setText("Total: ₱" + String.format("%.2f", total));

        subtotalPrice.revalidate();
        subtotalPrice.repaint();
    }

}
