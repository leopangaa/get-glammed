import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GlamUpLogin extends JFrame {

    static HashMap<String, String> accounts = GlamUpSignup.accounts;

    public GlamUpLogin() {
        Color bg = new Color(255, 230, 235);
        Color fieldBg = new Color(255, 242, 245);
        Color stroke = new Color(232, 206, 212);
        Color primary = new Color(233, 54, 112);
        Color primaryShadow = new Color(203, 44, 96);
        Color text = new Color(40, 40, 40);
        Font h1 = new Font("SansSerif", Font.BOLD, 24);
        Font labelFont = new Font("SansSerif", Font.PLAIN, 14);
        Font inputFont = new Font("SansSerif", Font.PLAIN, 14);

        setTitle("Get Glammed – Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        getContentPane().setBackground(bg);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setBorder(new EmptyBorder(16, 24, 8, 24));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);

        JLabel brand = new JLabel("Get Glammed");
        brand.setFont(new Font("SansSerif", Font.BOLD, 18));
        brand.setForeground(text);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(brand);

        JLabel backLabel = new JLabel("← Back");
        backLabel.setForeground(Color.BLACK);
        backLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        backLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        backLabel.setBorder(new EmptyBorder(8, 0, 0, 0));
        backLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new GetGlammed().setVisible(true);
                dispose();
            }
        });
        leftPanel.add(backLabel);

        top.add(leftPanel, BorderLayout.WEST);
        add(top, BorderLayout.NORTH);

        JPanel centerWrap = new JPanel(new GridBagLayout());
        centerWrap.setOpaque(false);
        add(centerWrap, BorderLayout.CENTER);

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(10, 0, 10, 0));

        ImageIcon backg = new ImageIcon(getClass().getResource("/images/logo.png"));
        Image img = backg.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(img));
        logoLabel.setOpaque(false);
        logoLabel.setBackground(new Color(255, 255, 255, 180));
        logoLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        logoPanel.setOpaque(false);
        logoPanel.add(logoLabel);

        form.add(logoPanel);
        form.add(Box.createVerticalStrut(20));

        JLabel title = new JLabel("Log in to your Account", SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(h1);
        title.setForeground(text);
        title.setBorder(new EmptyBorder(0, 0, 28, 0));
        form.add(title);

        form.add(makeLabel("Username", labelFont, text));
        PlaceholderField userField = new PlaceholderField("Enter your username", inputFont, fieldBg, stroke, 14);
        userField.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(userField);
        JLabel userWarning = new JLabel("Username is required");
        userWarning.setForeground(Color.RED);
        userWarning.setFont(new Font("SansSerif", Font.PLAIN, 12));
        userWarning.setVisible(false);
        userWarning.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(userWarning);
        form.add(Box.createVerticalStrut(14));

        form.add(makeLabel("Password", labelFont, text));
        ModernTogglePasswordField passField = new ModernTogglePasswordField("Enter your password", inputFont, fieldBg,
                stroke, 14);
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(passField);
        JLabel passWarning = new JLabel("Password is required");
        passWarning.setForeground(Color.RED);
        passWarning.setFont(new Font("SansSerif", Font.PLAIN, 12));
        passWarning.setVisible(false);
        passWarning.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(passWarning);
        form.add(Box.createVerticalStrut(14));
        form.add(Box.createVerticalStrut(18));

        RoundedButton loginBtn = new RoundedButton("Log In", primary, primaryShadow, 14);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setPreferredSize(new Dimension(380, 46));
        loginBtn.setMaximumSize(new Dimension(380, 46));
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginBtn.setForeground(Color.WHITE);
        JLabel loginError = new JLabel("Invalid username or password.");
        loginError.setForeground(Color.RED);
        loginError.setFont(new Font("SansSerif", Font.PLAIN, 12));
        loginError.setVisible(false);
        loginError.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(loginError);
        form.add(Box.createVerticalStrut(10));
        form.add(loginBtn);
        form.add(Box.createVerticalStrut(10));

        loginBtn.addActionListener(e -> {
            userWarning.setVisible(false);
            passWarning.setVisible(false);
            loginError.setVisible(false);

            boolean valid = true;
            if (userField.getText().trim().isEmpty()) {
                userWarning.setVisible(true);
                valid = false;
            }
            if (passField.getPassword().length == 0) {
                passWarning.setVisible(true);
                valid = false;
            }

            if (valid) {
                String username = userField.getText().trim();
                String password = new String(passField.getPassword());
                if (username.equals("admin") && password.equals("admin123")) {
                    new AdminDashboardPage().setVisible(true);
                    this.dispose();
                } else if (accounts.containsKey(username)) {
                    if (accounts.get(username).equals(password)) {
                        JOptionPane.showMessageDialog(this, "Login Successful!");
                        new GlamMakeupPage().setVisible(true);
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Incorrect Password.");
                    }
                } else {
                    loginError.setVisible(true);
                }
            }
        });

        JLabel bottomText = new JLabel("<html>Don't have an account? <b><u>Sign up</u></b></html>");
        bottomText.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottomText.setFont(new Font("SansSerif", Font.PLAIN, 12));
        bottomText.setForeground(new Color(70, 70, 70));
        bottomText.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bottomText.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new GlamUpSignup().setVisible(true);
                dispose();
            }
        });
        form.add(bottomText);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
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
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fieldBg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius * 2, radius * 2);
            super.paintComponent(g);
            if (getText().isEmpty() && !isFocusOwner()) {
                g2.setColor(new Color(160, 160, 160));
                FontMetrics fm = g2.getFontMetrics();
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(placeholder, 16, y);
            }
            g2.setColor(stroke);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius * 2, radius * 2);
            g2.dispose();
        }
    }

    static class ModernTogglePasswordField extends JPasswordField {
        private final String placeholder;
        private final Color fieldBg, stroke;
        private final int radius;
        private boolean showPassword = false;

        ModernTogglePasswordField(String placeholder, Font font, Color fieldBg, Color stroke, int radius) {
            this.placeholder = placeholder;
            this.fieldBg = fieldBg;
            this.stroke = stroke;
            this.radius = radius;
            setFont(font);
            setOpaque(false);
            setBorder(new EmptyBorder(12, 16, 12, 40));
            setPreferredSize(new Dimension(380, 44));
            setMaximumSize(new Dimension(380, 44));
            setEchoChar('•');

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int eyeX = getWidth() - 32;
                    if (e.getX() >= eyeX) {
                        showPassword = !showPassword;
                        setEchoChar(showPassword ? (char) 0 : '•');
                        repaint();
                    }
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fieldBg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius * 2, radius * 2);
            super.paintComponent(g);
            if (getPassword().length == 0 && !isFocusOwner()) {
                g2.setColor(new Color(160, 160, 160));
                FontMetrics fm = g2.getFontMetrics();
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(placeholder, 16, y);
            }
            g2.setColor(stroke);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius * 2, radius * 2);

            int size = 18;
            int x = getWidth() - size - 16;
            int y = (getHeight() - size) / 2;
            g2.setStroke(new BasicStroke(2));
            g2.setColor(Color.GRAY);
            g2.drawOval(x, y, size, size / 2);
            if (showPassword) {
                g2.fillOval(x + 6, y + 2, 6, 6);
            } else {
                g2.drawLine(x + 2, y + size / 2, x + size - 2, y);
            }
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

        @Override
        protected void paintComponent(Graphics g) {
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

class AdminDashboardPage extends JFrame {
    public AdminDashboardPage() {
        setTitle("Admin Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Welcome, Admin!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        add(label);
    }
}
