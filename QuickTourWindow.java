import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class QuickTourWindow extends JFrame implements ActionListener {

    JButton calculatorBtn, quizBtn, todoBtn, notesBtn, backBtn;

    public QuickTourWindow() {

        setTitle("Quick Tour - Your Daily Workspace");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // MAIN BACKGROUND
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 248, 255));

        // ================= TOP HEADER =================

        JPanel header = new JPanel(null);
        header.setPreferredSize(new Dimension(1100, 150));
        header.setBackground(new Color(30, 75, 170));

        JLabel heading = new JLabel("Explore Your Workspace");
        heading.setFont(new Font("Arial", Font.BOLD, 34));
        heading.setForeground(Color.WHITE);
        heading.setBounds(350, 28, 500, 45);

        JLabel subHeading = new JLabel("Choose a tool and start being productive");
        subHeading.setFont(new Font("Arial", Font.PLAIN, 18));
        subHeading.setForeground(new Color(220, 230, 255));
        subHeading.setBounds(355, 78, 500, 30);

        JLabel dots = new JLabel("......");
        dots.setFont(new Font("Arial", Font.BOLD, 20));
        dots.setForeground(new Color(255, 210, 60));
        dots.setBounds(70, 55, 120, 30);

        header.add(heading);
        header.add(subHeading);
        header.add(dots);

        // ================= CENTER AREA =================

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 35, 35));
        centerPanel.setBackground(new Color(245, 248, 255));
        centerPanel.setBorder(new EmptyBorder(55, 150, 40, 150));

        calculatorBtn = createDesignerButton("Calculator", new Color(55, 115, 210));
        quizBtn = createDesignerButton("Quiz", new Color(145, 85, 200));
        todoBtn = createDesignerButton("To-Do List", new Color(240, 150, 35));
        notesBtn = createDesignerButton("Notes", new Color(55, 160, 105));

        centerPanel.add(calculatorBtn);
        centerPanel.add(quizBtn);
        centerPanel.add(todoBtn);
        centerPanel.add(notesBtn);

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(new Color(245, 248, 255));
        bottomPanel.setBorder(new EmptyBorder(15, 0, 30, 0));

        backBtn = new JButton("Back to Home");
        backBtn.setFont(new Font("Arial", Font.BOLD, 16));
        backBtn.setForeground(Color.WHITE);
        backBtn.setBackground(new Color(85, 85, 85));
        backBtn.setFocusPainted(false);
        backBtn.setBorderPainted(false);
        backBtn.setPreferredSize(new Dimension(190, 45));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bottomPanel.add(backBtn);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        calculatorBtn.addActionListener(this);
        quizBtn.addActionListener(this);
        todoBtn.addActionListener(this);
        notesBtn.addActionListener(this);
        backBtn.addActionListener(this);

        setVisible(true);
    }

    // DESIGNER BUTTON METHOD
    private JButton createDesignerButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(new LineBorder(color.darker(), 2));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == calculatorBtn) {
            JFrame frame = new JFrame("Calculator");
            frame.setSize(600, 700);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(new Calculator());
            frame.setVisible(true);
        }

        if (e.getSource() == quizBtn) {
            JFrame frame = new JFrame("Quiz");
            frame.setSize(750, 550);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(new Quiz());
            frame.setVisible(true);
        }

        if (e.getSource() == todoBtn) {
            JFrame frame = new JFrame("To-Do List");
            frame.setSize(850, 600);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(new ToDoList());
            frame.setVisible(true);
        }

        if (e.getSource() == notesBtn) {
            JFrame frame = new JFrame("Notes");
            frame.setSize(950, 650);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(new Notes());
            frame.setVisible(true);
        }

        if (e.getSource() == backBtn) {
            dispose();
        }
    }
}