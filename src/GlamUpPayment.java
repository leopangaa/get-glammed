import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GlamUpPayment extends JFrame {

    private JPanel paymentOptionsPanel;
    private JLabel selectedPayment;
    private PlaceholderField nameField, mobileField;
    private ArrayList<GlamCartPage.CartItem> selectedItems;
    private double total = 0;

    private Color primary = new Color(233, 54, 112);
    private Color primaryShadow = new Color(203, 44, 96);

    public GlamUpPayment(ArrayList<GlamCartPage.CartItem> selectedItems) {
        this.selectedItems = selectedItems;

        Color bg = new Color(255, 230, 235);
        Color fieldBg = new Color(255, 242, 245);
        Color stroke = new Color(232, 206, 212);
        Color text = new Color(40, 40, 40);
        Font h1 = new Font("SansSerif", Font.BOLD, 28);
        Font labelFont = new Font("SansSerif", Font.PLAIN, 14);
        Font inputFont = new Font("SansSerif", Font.PLAIN, 14);

        setTitle("Get Glammed – Payment");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        getContentPane().setBackground(bg);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(new EmptyBorder(16, 24, 8, 24));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        backBtn.setForeground(Color.BLACK);
        backBtn.setFocusPainted(false);
        backBtn.setBorder(BorderFactory.createLineBorder(new Color(233, 54, 112), 1, true));
        backBtn.setBackground(UIManager.getColor("Button.background"));
        backBtn.addActionListener(e -> {
            this.dispose();
            new GlamCartPage(selectedItems.toArray(new GlamCartPage.CartItem[0])).setVisible(true);
        });
        topPanel.add(backBtn, BorderLayout.WEST);

        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo.png"));
        Image logoImg = logoIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(logoImg), SwingConstants.CENTER);

        JLabel brandTitle = new JLabel("Get Glammed");
        brandTitle.setFont(new Font("SansSerif", Font.BOLD, 28));
        brandTitle.setForeground(new Color(40, 40, 40));

        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        logoPanel.setOpaque(false);
        logoPanel.add(logo);
        logoPanel.add(brandTitle);

        topPanel.add(logoPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerWrap = new JPanel(new GridBagLayout());
        centerWrap.setOpaque(false);
        add(centerWrap, BorderLayout.CENTER);

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(24, 0, 24, 0));

        JLabel title = new JLabel("Payment", SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(h1);
        title.setForeground(text);
        title.setBorder(new EmptyBorder(0, 0, 28, 0));
        form.add(title);

        form.add(makeLabel("Customer Name", labelFont, text));
        nameField = new PlaceholderField("Enter your full name", inputFont, fieldBg, stroke, 14);
        form.add(Box.createVerticalStrut(6));
        form.add(nameField);
        form.add(Box.createVerticalStrut(16));

        form.add(makeLabel("Mobile Number", labelFont, text));
        form.add(Box.createVerticalStrut(6));
        mobileField = new PlaceholderField("Enter your mobile number", inputFont, fieldBg, stroke, 14);
        form.add(mobileField);
        form.add(Box.createVerticalStrut(16));

        form.add(makeLabel("Order Summary", labelFont, text));
        form.add(Box.createVerticalStrut(6));
        JTextArea summary = new JTextArea();
        summary.setFont(inputFont);
        summary.setEditable(false);
        summary.setBackground(fieldBg);
        summary.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(stroke),
                new EmptyBorder(12, 16, 12, 16)));
        summary.setAlignmentX(Component.CENTER_ALIGNMENT);
        summary.setMaximumSize(new Dimension(380, 150));

        StringBuilder sb = new StringBuilder();
        total = 0;
        for (GlamCartPage.CartItem item : selectedItems) {
            sb.append(item.name).append(" x").append(item.quantity)
              .append(" - ₱").append(String.format("%.2f", item.getPrice() * item.quantity)).append("\n");
            total += item.getPrice() * item.quantity;
        }
        sb.append("\nTotal: ₱").append(String.format("%.2f", total));
        summary.setText(sb.toString());
        form.add(summary);
        form.add(Box.createVerticalStrut(22));

        form.add(makeLabel("Payment Methods", labelFont, text));
        form.add(Box.createVerticalStrut(6));
        paymentOptionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 10));
        paymentOptionsPanel.setOpaque(false);

        String[] methods = {"Credit Card", "GCash", "PayPal", "Cash on Delivery"};
        for (String method : methods) {
            JLabel option = new JLabel(method, SwingConstants.CENTER);
            option.setOpaque(true);
            option.setBackground(Color.WHITE);
            option.setBorder(BorderFactory.createLineBorder(stroke, 2, true));
            option.setFont(new Font("SansSerif", Font.PLAIN, 14));
            option.setForeground(text);
            option.setPreferredSize(new Dimension(150, 40));
            option.setCursor(new Cursor(Cursor.HAND_CURSOR));
            option.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    selectPayment(option);
                }
            });
            paymentOptionsPanel.add(option);
        }
        form.add(paymentOptionsPanel);
        form.add(Box.createVerticalStrut(28));

        RoundedButton payBtn = new RoundedButton("Pay Now", primary, primaryShadow, 14);
        payBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        payBtn.setPreferredSize(new Dimension(380, 46));
        payBtn.setMaximumSize(new Dimension(380, 46));
        payBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        payBtn.setForeground(Color.WHITE);
        payBtn.setBorder(new EmptyBorder(8, 0, 8, 0));
        payBtn.addActionListener(e -> processPayment());
        form.add(payBtn);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        centerWrap.add(form, gbc);
    }

    private JLabel makeLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text, SwingConstants.LEFT);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        lbl.setFont(font);
        lbl.setForeground(color);
        lbl.setBorder(new EmptyBorder(0, 4, 6, 4));
        return lbl;
    }

    private void selectPayment(JLabel option) {
        if (selectedPayment != null) {
            selectedPayment.setBackground(Color.WHITE);
            selectedPayment.setForeground(Color.BLACK);
        }
        option.setBackground(primary);
        option.setForeground(Color.WHITE);
        selectedPayment = option;
    }

    private void processPayment() {
        String name = nameField.getText().trim();
        String mobile = mobileField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!mobile.matches("\\d{10,11}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid 10–11 digit mobile number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (selectedPayment == null) {
            JOptionPane.showMessageDialog(this, "Please select a payment method.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder receipt = new StringBuilder();
        receipt.append("Payment Successful!\n\n");
        receipt.append("Customer: ").append(name).append("\n");
        receipt.append("Mobile: ").append(mobile).append("\n");
        receipt.append("Method: ").append(selectedPayment.getText()).append("\n\n");
        receipt.append("Items:\n");
        for (GlamCartPage.CartItem item : selectedItems) {
            receipt.append(item.name).append(" x").append(item.quantity)
                   .append(" - ₱").append(String.format("%.2f", item.getPrice() * item.quantity)).append("\n");
        }
        receipt.append("\nTotal Paid: ₱").append(String.format("%.2f", total));

        JOptionPane.showMessageDialog(this, receipt.toString(), "Payment Receipt", JOptionPane.INFORMATION_MESSAGE);
        this.dispose();
    }

    static class PlaceholderField extends JTextField {
        private final String placeholder;
        private final Color fieldBg, stroke;
        private final int radius;

        PlaceholderField(String placeholder, Font font, Color fieldBg, Color stroke, int radius) {
            this.placeholder = placeholder;
            this.fieldBg = fieldBg;
            this.stroke = stroke;
            this.radius = radius;
            setFont(font);
            setOpaque(false);
            setBorder(new EmptyBorder(12, 16, 12, 16));
            setPreferredSize(new Dimension(380, 44));
            setMaximumSize(new Dimension(380, 44));
            addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) { repaint(); }
                @Override public void focusLost(FocusEvent e) { repaint(); }
            });
        }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fieldBg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius * 2, radius * 2);
            super.paintComponent(g);
            if (getText().isEmpty() && !isFocusOwner()) {
                g2.setColor(new Color(160, 160, 160));
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(placeholder, 16, y);
            }
            g2.setColor(stroke);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius * 2, radius * 2);
            g2.dispose();
        }
    }

    static class RoundedButton extends JButton {
        private final Color base, shadow;
        private final int radius;

        RoundedButton(String text, Color base, Color shadow, int radius) {
            super(text);
            this.base = base;
            this.shadow = shadow;
            this.radius = radius;
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setColor(shadow);
            g2.fillRoundRect(2, 4, w - 4, h - 4, radius * 2, radius * 2);
            g2.setColor(base);
            g2.fillRoundRect(0, 0, w - 4, h - 6, radius * 2, radius * 2);
            FontMetrics fm = g2.getFontMetrics(getFont());
            int x = (w - fm.stringWidth(getText())) / 2 - 2;
            int y = (h - fm.getHeight()) / 2 + fm.getAscent() - 3;
            g2.setColor(Color.WHITE);
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }
}
