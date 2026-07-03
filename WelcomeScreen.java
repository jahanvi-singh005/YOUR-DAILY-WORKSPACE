import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class WelcomeScreen extends JFrame implements ActionListener {

    JButton quickTourButton;
    JButton closeButton;

    public WelcomeScreen() {

        setTitle("Your Daily Workspace");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(new Color(242, 246, 252));

        // BIG BLUE HEADER
        JPanel header = new JPanel(null);
        header.setBounds(0, 0, 1600, 230);
        header.setBackground(new Color(25, 70, 160));

        JLabel star = new JLabel("✦");
        star.setFont(new Font("Arial", Font.BOLD, 65));
        star.setForeground(new Color(255, 210, 80));
        star.setBounds(120, 70, 80, 80);

        JLabel title = new JLabel("YOUR DAILY WORKSPACE");
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(Color.WHITE);
        title.setBounds(220, 62, 900, 55);

        JLabel subtitle = new JLabel("Stay organized, focused and productive every day");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 22));
        subtitle.setForeground(new Color(220, 232, 255));
        subtitle.setBounds(225, 125, 850, 35);

        header.add(star);
        header.add(title);
        header.add(subtitle);

        // BIG CENTER CARD
        JPanel card = new JPanel(null);
        card.setBounds(300, 310, 1000, 390);
        card.setBackground(Color.WHITE);

        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(205, 215, 235), 3, true),
                new EmptyBorder(10, 10, 10, 10)
        ));

        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 38));
        welcome.setForeground(new Color(35, 55, 95));
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        welcome.setBounds(250, 50, 500, 55);

        JLabel message = new JLabel(
                "<html><center>Access your Calculator, Quiz, To-Do List and Notes<br>"
                + "from one simple workspace.</center></html>"
        );
        message.setFont(new Font("Arial", Font.PLAIN, 23));
        message.setForeground(new Color(100, 110, 130));
        message.setHorizontalAlignment(SwingConstants.CENTER);
        message.setBounds(180, 125, 640, 70);

        // BIG QUICK TOUR BUTTON
        quickTourButton = new JButton("Quick Tour");
        quickTourButton.setFont(new Font("Arial", Font.BOLD, 25));
        quickTourButton.setForeground(Color.WHITE);
        quickTourButton.setBackground(new Color(45, 110, 210));
        quickTourButton.setFocusPainted(false);
        quickTourButton.setBorderPainted(false);
        quickTourButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        quickTourButton.setBounds(180, 250, 290, 75);
        quickTourButton.addActionListener(this);

        // BIG CLOSE BUTTON
        closeButton = new JButton("Close");
        closeButton.setFont(new Font("Arial", Font.BOLD, 25));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBackground(new Color(210, 70, 70));
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.setBounds(530, 250, 290, 75);
        closeButton.addActionListener(this);

        card.add(welcome);
        card.add(message);
        card.add(quickTourButton);
        card.add(closeButton);

        JLabel footer = new JLabel("© 2026 Your Daily Workspace  |  Java Swing Project");
        footer.setFont(new Font("Arial", Font.PLAIN, 18));
        footer.setForeground(new Color(115, 125, 145));
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBounds(450, 750, 700, 35);

        mainPanel.add(header);
        mainPanel.add(card);
        mainPanel.add(footer);

        add(mainPanel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == quickTourButton) {
            new QuickTourWindow();
        }

        if (e.getSource() == closeButton) {

            int answer = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to close the application?",
                    "Close Dashboard",
                    JOptionPane.YES_NO_OPTION
            );

            if (answer == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new WelcomeScreen();
    }
}