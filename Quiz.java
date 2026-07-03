import java.awt.*;
import javax.swing.*;

public class Quiz extends JPanel {

    private JLabel questionLabel;
    private JRadioButton option1, option2, option3, option4;
    private ButtonGroup group;
    private JButton nextButton;

    private int currentQuestion = 0;
    private int score = 0;

    String[] questions = {
            "1. Which language is used for Java Swing?",
            "2. Which company developed Java?",
            "3. Which keyword creates an object?",
            "4. Which package contains JButton?",
            "5. Java is a ______ language."
    };

    String[][] options = {
            {"Python","Java","C","HTML"},
            {"Microsoft","Sun Microsystems","Google","Apple"},
            {"create","new","class","make"},
            {"java.io","javax.swing","java.util","java.sql"},
            {"Programming","Database","Browser","Operating System"}
    };

    int[] answers = {1,1,1,1,0};

    public Quiz() {

        setLayout(null);
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Java Quiz");
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setBounds(250,20,250,40);

        questionLabel = new JLabel();
        questionLabel.setBounds(80,100,600,30);
        questionLabel.setFont(new Font("Arial",Font.BOLD,18));

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();

        option1.setBounds(100,160,300,30);
        option2.setBounds(100,200,300,30);
        option3.setBounds(100,240,300,30);
        option4.setBounds(100,280,300,30);

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        nextButton = new JButton("Next");
        nextButton.setBounds(250,360,120,40);

        add(title);
        add(questionLabel);
        add(option1);
        add(option2);
        add(option3);
        add(option4);
        add(nextButton);

        loadQuestion();

        nextButton.addActionListener(e -> checkAnswer());
    }

    private void loadQuestion(){

        group.clearSelection();

        questionLabel.setText(questions[currentQuestion]);

        option1.setText(options[currentQuestion][0]);
        option2.setText(options[currentQuestion][1]);
        option3.setText(options[currentQuestion][2]);
        option4.setText(options[currentQuestion][3]);

    }

    private void checkAnswer(){

        int selected = -1;

        if(option1.isSelected()) selected = 0;
        if(option2.isSelected()) selected = 1;
        if(option3.isSelected()) selected = 2;
        if(option4.isSelected()) selected = 3;

        if(selected == answers[currentQuestion])
            score++;

        currentQuestion++;

        if(currentQuestion < questions.length){

            loadQuestion();

        }else{

            JOptionPane.showMessageDialog(this,
                    "Quiz Finished!\n\nScore : "
                            + score + " / " + questions.length);

            currentQuestion = 0;
            score = 0;
            loadQuestion();

        }

    }

}
