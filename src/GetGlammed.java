import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class GetGlammed extends JFrame {
    static class RoundedButton extends JButton {
        private int cornerRadius = 30;

        public RoundedButton(String text, Color bg, Color fg) {
            super(text);
            setBackground(bg);
            setForeground(fg);
            setFocusPainted(false);
            setFont(new Font("SansSerif", Font.BOLD, 18));
            setBorderPainted(false);
            setContentAreaFilled(false);
            setPreferredSize(new Dimension(150, 50));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.setColor(getForeground());
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

    public GetGlammed() {
        setTitle("Get Glammed");
        setUndecorated(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel backgroundPanel = new JPanel() {
            ImageIcon bg = new ImageIcon(getClass().getResource("/images/background.jpg"));
            Image img = bg.getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        
        backgroundPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo.png"));
        Image logoImg = logoIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logoImg));
        logoLabel.setOpaque(false);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 80, 0));
        logoPanel.setOpaque(false);
        logoPanel.add(logoLabel);

        leftPanel.add(logoPanel);
        leftPanel.add(Box.createVerticalStrut(20));

        JLabel subtitle = new JLabel("Enhance your Beauty");
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 36));
        subtitle.setForeground(Color.WHITE);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel("<html><div style='width:400px;'>"
                + "From foundations that do more to effortlessly<br>"
                + "expressive colour. Explore the possibilities."
                + "</div></html>");
        description.setFont(new Font("SansSerif", Font.PLAIN, 20));
        description.setForeground(Color.WHITE);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        buttonPanel.setOpaque(false);

        RoundedButton loginBtn = new RoundedButton("Log in", new Color(255, 105, 180), Color.WHITE);
        loginBtn.addActionListener(e -> {
            new GlamUpLogin().setVisible(true);
            this.dispose();
        });

        RoundedButton signInBtn = new RoundedButton("Sign Up", Color.WHITE, Color.DARK_GRAY);
        signInBtn.addActionListener(e -> {
            new GlamUpSignup().setVisible(true);
            this.dispose();
        });

        buttonPanel.add(loginBtn);
        buttonPanel.add(signInBtn);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(subtitle);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(buttonPanel);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        backgroundPanel.add(leftPanel, gbc);

        ImageIcon titleIcon = new ImageIcon(getClass().getResource("/images/text_title.png"));
        Image titleImage = titleIcon.getImage().getScaledInstance(700, 400, Image.SCALE_SMOOTH);
        JLabel titleLabel = new JLabel(new ImageIcon(titleImage));
        titleLabel.setOpaque(false);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        backgroundPanel.add(titleLabel, gbc);

        add(backgroundPanel);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GetGlammed().setVisible(true));
    }
}
