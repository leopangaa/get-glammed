import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GlamUpSignup extends JFrame {

    public static final HashMap<String, String> accounts = new HashMap<>();

    public GlamUpSignup() {
        Color bg = new Color(255, 230, 235);
        Color fieldBg = new Color(255, 242, 245);
        Color stroke = new Color(232, 206, 212);
        Color primary = new Color(233, 54, 112);
        Color primaryShadow = new Color(203, 44, 96);
        Color text = new Color(40, 40, 40);
        Font h1 = new Font("SansSerif", Font.BOLD, 28);
        Font labelFont = new Font("SansSerif", Font.PLAIN, 14);
        Font inputFont = new Font("SansSerif", Font.PLAIN, 14);

        setTitle("Get Glammed – Create your account");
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

        JLabel title = new JLabel("Create your account", SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(h1);
        title.setForeground(text);
        title.setBorder(new EmptyBorder(0, 0, 28, 0));
        form.add(title);

        form.add(makeLabel("Username", labelFont, text));
        PlaceholderField usernameField = new PlaceholderField("Enter your username", inputFont, fieldBg, stroke, 14);
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(usernameField);
        JLabel usernameWarning = new JLabel("Username is required or already taken");
        usernameWarning.setForeground(Color.RED);
        usernameWarning.setFont(new Font("SansSerif", Font.PLAIN, 12));
        usernameWarning.setVisible(false);
        usernameWarning.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(usernameWarning);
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

        RoundedButton signup = new RoundedButton("Sign Up", primary, primaryShadow, 14);
        signup.setAlignmentX(Component.CENTER_ALIGNMENT);
        signup.setPreferredSize(new Dimension(380, 46));
        signup.setMaximumSize(new Dimension(380, 46));
        signup.setFont(new Font("SansSerif", Font.BOLD, 14));
        signup.setForeground(Color.WHITE);
        signup.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (accounts.containsKey(username)) {
                JOptionPane.showMessageDialog(this, "Username already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            accounts.put(username, password);

            JOptionPane.showMessageDialog(this, "Account created successfully!");
            dispose();
            new GlamUpLogin().setVisible(true);
            this.dispose();
        });
        form.add(signup);
        form.add(Box.createVerticalStrut(10));

        JLabel terms = new JLabel(
                "<html><div style='text-align:center;'>By creating an account, you agree to our <b>Terms of Service</b> and <b>Privacy Policy</b>.</div></html>");
        terms.setAlignmentX(Component.CENTER_ALIGNMENT);
        terms.setFont(new Font("SansSerif", Font.PLAIN, 12));
        terms.setForeground(new Color(110, 110, 110));
        terms.setBorder(new EmptyBorder(8, 0, 0, 0));
        form.add(terms);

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
        private boolean showPassword = false, hover = false;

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
            addMouseMotionListener(new MouseAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    int eyeX = getWidth() - 32;
                    hover = e.getX() >= eyeX;
                    repaint();
                }
            });
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }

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
            int size = hover ? 20 : 18;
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
