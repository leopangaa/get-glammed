import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class AdminDashboardPage extends JFrame {
    public AdminDashboardPage() {
        setTitle("Admin Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(true);

        JLabel label = new JLabel("Welcome, Admin!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        add(label);

        Timer timer = new Timer(2000, (ActionEvent e) -> {
            dispose();
            new GlamUpDashboard();
        });
        timer.setRepeats(false);
        timer.start();
    }
}
