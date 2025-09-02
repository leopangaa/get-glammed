import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class GlamMakeupPage extends JFrame {

    private JPanel gridPanel;
    public static JButton cartButton;
    public static ArrayList<GlamCartPage.CartItem> cart = new ArrayList<>();
    private HashMap<String, ArrayList<Review>> reviewsMap = new HashMap<>();

    public GlamMakeupPage() {

        setTitle("Get Glammed - Makeup");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        for (ProductManager.Product product : ProductManager.products) {
            ArrayList<Review> sampleReviews = new ArrayList<>();
            sampleReviews.add(new Review(5, "Amazing product! Love it.", product.name));
            sampleReviews.add(new Review(4, "Good quality, worth trying.", product.name));
            sampleReviews.add(new Review(3, "Not bad, but expected more.", product.name));
            reviewsMap.put(product.id, sampleReviews);
        }

        JPanel bgPanel = new JPanel(new BorderLayout());
        bgPanel.setBackground(new Color(255, 228, 232));
        setContentPane(bgPanel);

        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(255, 228, 232));
        navBar.setBorder(new EmptyBorder(10, 20, 10, 20));

        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo.png"));
        Image logoImg = logoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(logoImg), SwingConstants.CENTER);

        JLabel logoText = new JLabel("GET GLAMMED");
        logoText.setFont(new Font("Arial", Font.BOLD, 16));
        logoText.setForeground(Color.BLACK);

        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        logoPanel.setBackground(new Color(255, 228, 232));
        logoPanel.add(logo);
        logoPanel.add(logoText);
        navBar.add(logoPanel, BorderLayout.WEST);

        JPanel navIcons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        navIcons.setBackground(new Color(255, 228, 232));

        JButton reviewsBtn = createNavButton("Reviews", 15, 8);

        reviewsBtn.addActionListener(e -> {
            JDialog dialog = new JDialog(this, "All Product Reviews", true);
            dialog.setSize(500, 600);
            dialog.setLocationRelativeTo(this);
            dialog.setLayout(new BorderLayout());

            JPanel reviewPanel = new JPanel();
            reviewPanel.setLayout(new BoxLayout(reviewPanel, BoxLayout.Y_AXIS));
            reviewPanel.setBackground(new Color(255, 228, 232));
            reviewPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

            for (String productId : reviewsMap.keySet()) {
                ArrayList<Review> reviews = reviewsMap.get(productId);
                if (reviews != null) {
                    for (Review r : reviews) {
                        JPanel card = new JPanel();
                        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
                        card.setBackground(Color.WHITE);
                        card.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(new Color(255, 192, 203), 1, true),
                                new EmptyBorder(8, 12, 8, 12)));
                        card.setMaximumSize(new Dimension(450, 80));

                        JPanel starsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
                        starsPanel.setBackground(Color.WHITE);
                        Font starFont = new Font("Dialog", Font.BOLD, 20);
                        for (int i = 0; i < r.stars; i++) {
                            JLabel starLabel = new JLabel("\u2605");
                            starLabel.setFont(starFont);
                            starLabel.setForeground(new Color(233, 54, 112));
                            starsPanel.add(starLabel);
                        }
                        for (int i = r.stars; i < 5; i++) {
                            JLabel starLabel = new JLabel("\u2606");
                            starLabel.setFont(starFont);
                            starLabel.setForeground(new Color(220, 220, 220));
                            starsPanel.add(starLabel);
                        }
                        card.add(starsPanel);

                        JLabel comment = new JLabel(
                            "<html><div style='width:420px; text-align:center;'><b>Product:</b> " + r.productName +
                            "<br>" + r.comment + "</div></html>");
                        comment.setFont(new Font("Arial", Font.PLAIN, 13));
                        comment.setAlignmentX(Component.CENTER_ALIGNMENT);
                        card.add(comment);

                        reviewPanel.add(card);
                        reviewPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                    }
                }
            }

            JScrollPane scrollPane = new JScrollPane(reviewPanel);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            dialog.add(scrollPane, BorderLayout.CENTER);
            dialog.setVisible(true);
        });

        cartButton = new JButton("Cart (" + GlamMakeupPage.cart.size() + ")");
        cartButton.setFocusPainted(false);
        cartButton.setBackground(new Color(255, 182, 193));
        cartButton.addActionListener(e -> {
            GlamCartPage.CartItem[] items = GlamMakeupPage.cart.toArray(new GlamCartPage.CartItem[0]);
            new GlamCartPage(items).setVisible(true);
            this.dispose();
        });

        navIcons.add(cartButton);
        navIcons.add(reviewsBtn);
        navBar.add(navIcons, BorderLayout.EAST);
        bgPanel.add(navBar, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(255, 228, 232));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 50, 20, 50));

        JLabel title = new JLabel("Makeup");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JPanel searchPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 35, 35);
            }

            @Override
            public Insets getInsets() {
                return new Insets(0, 10, 0, 10);
            }
        };
        searchPanel.setLayout(new BorderLayout());
        searchPanel.setMaximumSize(new Dimension(600, 40));
        searchPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchPanel.setOpaque(false);

        JLabel searchIconLabel = new JLabel("🔍");
        searchIconLabel.setBorder(new EmptyBorder(0, 10, 0, 5));
        searchPanel.add(searchIconLabel, BorderLayout.WEST);

        JTextField searchBar = new JTextField("Search for products");
        searchBar.setFont(new Font("Arial", Font.PLAIN, 13));
        searchBar.setForeground(Color.GRAY);
        searchBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        searchBar.setOpaque(false);
        searchPanel.add(searchBar, BorderLayout.CENTER);

        searchBar.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (searchBar.getText().equals("Search for products")) {
                    searchBar.setText("");
                    searchBar.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (searchBar.getText().isEmpty()) {
                    searchBar.setText("Search for products");
                    searchBar.setForeground(Color.GRAY);
                }
            }
        });

        mainPanel.add(searchPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel gridWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        gridWrapper.setBackground(new Color(255, 228, 232));
        gridPanel = new JPanel(new GridLayout(0, 4, 20, 20));
        gridPanel.setBackground(new Color(255, 228, 232));
        gridWrapper.add(gridPanel);
        mainPanel.add(gridWrapper);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        bgPanel.add(scrollPane, BorderLayout.CENTER);

        searchBar.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                filterProducts(searchBar.getText());
            }

            public void removeUpdate(DocumentEvent e) {
                filterProducts(searchBar.getText());
            }

            public void changedUpdate(DocumentEvent e) {
                filterProducts(searchBar.getText());
            }
        });

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton logoutBtn = new JButton("Log Out");
        logoutBtn.setBackground(new Color(255, 105, 180));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        logoutBtn.addActionListener(e -> {
            this.dispose();
            new GlamUpLogin().setVisible(true);
        });

        bottomPanel.add(logoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        displayProducts(ProductManager.products.toArray(new ProductManager.Product[0]));
    }

    private JButton createNavButton(String text, int hPad, int vPad) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(245, 235, 238));
        btn.setBorder(BorderFactory.createEmptyBorder(vPad, hPad, vPad, hPad));
        btn.setFont(new Font("Arial", Font.PLAIN, 13));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    private void displayProducts(ProductManager.Product products[]) {

        gridPanel.removeAll();
        for (ProductManager.Product product : products) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JLabel id = new JLabel("ID: " + product.id);
            id.setFont(new Font("Arial", Font.PLAIN, 11));
            id.setForeground(Color.DARK_GRAY);
            id.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel name = new JLabel(product.name);
            name.setFont(new Font("Arial", Font.BOLD, 13));
            name.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel desc = new JLabel(
                    "<html><div style='width:140px; text-align:center;'>" + product.description + "</div></html>");
            desc.setFont(new Font("Arial", Font.PLAIN, 11));
            desc.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel price = new JLabel(String.valueOf(product.price));
            price.setFont(new Font("Arial", Font.BOLD, 12));
            price.setForeground(new Color(0, 128, 0));
            price.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton addToCartBtn = new JButton("Add to Cart");
            addToCartBtn.setBackground(new Color(255, 192, 203));
            addToCartBtn.setFocusPainted(false);
            addToCartBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            addToCartBtn.addActionListener(e -> {
                String prodId = product.id;
                String prodName = product.name;
                String prodDesc = product.description;
                String priceText = String.valueOf(product.price);

                cart.add(new GlamCartPage.CartItem(prodId, prodName, prodDesc, priceText));
                cartButton.setText("Cart (" + cart.size() + ")");
                JOptionPane.showMessageDialog(this, prodName + " added to cart!");
            });

            JButton reviewButton = new JButton("Reviews ⭐");
            reviewButton.setBackground(new Color(255, 182, 193));
            reviewButton.setForeground(Color.WHITE);
            reviewButton.setBorderPainted(false);
            reviewButton.setFocusPainted(false);
            reviewButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            reviewButton.addActionListener(e -> openReviewDialog(product.id, product.name));

            card.add(Box.createRigidArea(new Dimension(0, 5)));
            card.add(id);
            card.add(name);
            card.add(desc);
            card.add(price);
            card.add(addToCartBtn);
            card.add(reviewButton);

            gridPanel.add(card);
        }

        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private void filterProducts(String query) {
        ProductManager.Product[] productsArray = ProductManager.products.toArray(new ProductManager.Product[0]);
        if (query.equalsIgnoreCase("Search for products") || query.trim().isEmpty()) {
            displayProducts(productsArray);
            return;
        }
        ArrayList<ProductManager.Product> filtered = new ArrayList<>();
        for (ProductManager.Product p : ProductManager.products) {
            if (p.name.toLowerCase().contains(query.toLowerCase()) ||
                    p.description.toLowerCase().contains(query.toLowerCase()) ||
                    String.valueOf(p.price).contains(query.toLowerCase())) {
                filtered.add(p);
            }
        }
        displayProducts(productsArray);
    }

    private void openReviewDialog(String productId, String productName) {
        JDialog dialog = new JDialog(this, "Reviews - " + productName, true);
        dialog.setSize(480, 520);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel reviewPanel = new JPanel();
        reviewPanel.setLayout(new BoxLayout(reviewPanel, BoxLayout.Y_AXIS));
        reviewPanel.setBackground(new Color(255, 245, 248));
        reviewPanel.setBorder(new EmptyBorder(16, 16, 16, 16));

        JScrollPane scrollPane = new JScrollPane(reviewPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        dialog.add(scrollPane, BorderLayout.CENTER);

        ArrayList<Review> reviews = reviewsMap.getOrDefault(productId, new ArrayList<>());
        reviewPanel.removeAll();
        if (reviews.isEmpty()) {
            JLabel noReviews = new JLabel("No reviews yet. Be the first to review!");
            noReviews.setFont(new Font("Arial", Font.ITALIC, 14));
            noReviews.setForeground(Color.GRAY);
            noReviews.setAlignmentX(Component.CENTER_ALIGNMENT);
            reviewPanel.add(noReviews);
        } else {
            for (Review r : reviews) {
                reviewPanel.add(createReviewCard(r));
                reviewPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }

        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(255, 245, 248));
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel ratingLabel = new JLabel("Your Rating:");
        ratingLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        ratingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel starsInputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        starsInputPanel.setBackground(new Color(255, 245, 248));
        ButtonGroup starGroup = new ButtonGroup();
        JRadioButton[] starButtons = new JRadioButton[5];
        Font starFont = new Font("Dialog", Font.BOLD, 20);
        for (int i = 0; i < 5; i++) {
            starButtons[i] = new JRadioButton("\u2605");
            starButtons[i].setFont(starFont);
            starButtons[i].setForeground(new Color(233, 54, 112));
            starButtons[i].setBackground(new Color(255, 245, 248));
            starButtons[i].setFocusPainted(false);
            starGroup.add(starButtons[i]);
            starsInputPanel.add(starButtons[i]);
        }
        starButtons[4].setSelected(true);

        JLabel commentLabel = new JLabel("Your Review:");
        commentLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        commentLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField commentField = new JTextField();
        commentField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        commentField.setFont(new Font("Arial", Font.PLAIN, 13));
        commentField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(233, 54, 112), 1, true),
            new EmptyBorder(6, 8, 6, 8)
        ));

        JButton submitBtn = new JButton("Submit Review");
        submitBtn.setBackground(new Color(233, 54, 112));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(new Font("Arial", Font.BOLD, 13));
        submitBtn.setFocusPainted(false);
        submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        submitBtn.addActionListener(e -> {
            int rating = 1;
            for (int i = 0; i < 5; i++) {
                if (starButtons[i].isSelected()) rating = i + 1;
            }
            String comment = commentField.getText().trim();
            if (comment.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please enter your review.", "Missing Comment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Review newReview = new Review(rating, comment, productName);
            reviews.add(newReview);
            reviewsMap.put(productId, reviews);

            if (reviews.size() == 1) reviewPanel.removeAll();
            reviewPanel.add(createReviewCard(newReview));
            reviewPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            reviewPanel.revalidate();
            reviewPanel.repaint();

            commentField.setText("");
            starButtons[4].setSelected(true);
        });

        inputPanel.add(ratingLabel);
        inputPanel.add(starsInputPanel);
        inputPanel.add(Box.createVerticalStrut(6));
        inputPanel.add(commentLabel);
        inputPanel.add(commentField);
        inputPanel.add(Box.createVerticalStrut(8));
        inputPanel.add(submitBtn);

        dialog.add(inputPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private JPanel createReviewCard(Review r) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 192, 203), 1, true),
                new EmptyBorder(8, 12, 8, 12)));
        card.setMaximumSize(new Dimension(420, 70));

        JPanel starsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        starsPanel.setBackground(Color.WHITE);
        Font starFont = new Font("Dialog", Font.BOLD, 20);
        for (int i = 0; i < r.stars; i++) {
            JLabel starLabel = new JLabel("\u2605");
            starLabel.setFont(starFont);
            starLabel.setForeground(new Color(233, 54, 112));
            starsPanel.add(starLabel);
        }
        for (int i = r.stars; i < 5; i++) {
            JLabel starLabel = new JLabel("\u2606");
            starLabel.setFont(starFont);
            starLabel.setForeground(new Color(220, 220, 220));
            starsPanel.add(starLabel);
        }
        card.add(starsPanel);

        JLabel comment = new JLabel("<html><div style='width:380px; text-align:center;'>" + r.comment + "</div></html>");
        comment.setAlignmentX(Component.CENTER_ALIGNMENT);
        comment.setFont(new Font("Arial", Font.PLAIN, 14));
        comment.setForeground(new Color(60, 60, 60));
        card.add(comment);

        return card;
    }

    private static class Review {
        int stars;
        String comment;
        String productName;

        public Review(int stars, String comment, String productName) {
            this.stars = stars;
            this.comment = comment;
            this.productName = productName;
        }
    }
}
