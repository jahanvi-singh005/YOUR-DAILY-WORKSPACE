import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class Notes extends JPanel implements ActionListener {

    JTextField titleField;
    JTextArea noteArea;

    JButton saveBtn;
    JButton clearBtn;
    JButton deleteBtn;

    File file = new File("notes.txt");

    public Notes() {

        setLayout(new BorderLayout());
        setBackground(new Color(240,245,250));

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(40,70,150));
        header.setPreferredSize(new Dimension(100,70));

        JLabel heading = new JLabel("  My Notes");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 26));

        header.add(heading, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // ================= BODY =================

        JPanel body = new JPanel(null);
        body.setBackground(Color.WHITE);

        JLabel title = new JLabel("Title");
        title.setBounds(40,30,100,25);
        title.setFont(new Font("Arial",Font.BOLD,16));

        titleField = new JTextField();
        titleField.setBounds(40,60,600,35);
        titleField.setFont(new Font("Arial",Font.PLAIN,16));

        JLabel note = new JLabel("Write Notes");
        note.setBounds(40,110,150,25);
        note.setFont(new Font("Arial",Font.BOLD,16));

        noteArea = new JTextArea();
        noteArea.setFont(new Font("Segoe UI",Font.PLAIN,16));
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(noteArea);
        scroll.setBounds(40,140,800,320);

        saveBtn = new JButton("Save");
        clearBtn = new JButton("Clear");
        deleteBtn = new JButton("Delete");

        Font buttonFont = new Font("Arial",Font.BOLD,15);

        saveBtn.setFont(buttonFont);
        clearBtn.setFont(buttonFont);
        deleteBtn.setFont(buttonFont);

        saveBtn.setBounds(40,490,120,40);
        clearBtn.setBounds(190,490,120,40);
        deleteBtn.setBounds(340,490,120,40);

        saveBtn.setBackground(new Color(76,175,80));
        saveBtn.setForeground(Color.WHITE);

        clearBtn.setBackground(new Color(255,193,7));

        deleteBtn.setBackground(new Color(244,67,54));
        deleteBtn.setForeground(Color.WHITE);

        saveBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        body.add(title);
        body.add(titleField);
        body.add(note);
        body.add(scroll);
        body.add(saveBtn);
        body.add(clearBtn);
        body.add(deleteBtn);

        add(body, BorderLayout.CENTER);

        loadNotes();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==saveBtn){

            try{

                PrintWriter out = new PrintWriter(file);

                out.println(titleField.getText());
                out.println("-----");
                out.println(noteArea.getText());

                out.close();

                JOptionPane.showMessageDialog(this,
                        "Notes Saved Successfully!");

            }
            catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Error Saving File");

            }

        }

        if(e.getSource()==clearBtn){

            titleField.setText("");
            noteArea.setText("");

        }

        if(e.getSource()==deleteBtn){

            titleField.setText("");
            noteArea.setText("");

            if(file.exists())
                file.delete();

            JOptionPane.showMessageDialog(this,
                    "Notes Deleted!");

        }

    }

    private void loadNotes(){

        try{

            if(!file.exists())
                return;

            BufferedReader br = new BufferedReader(new FileReader(file));

            titleField.setText(br.readLine());

            br.readLine();

            String line;

            while((line=br.readLine())!=null){

                noteArea.append(line + "\n");

            }

            br.close();

        }
        catch(Exception ex){

            // Ignore if file doesn't exist

        }

    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("My Notes");

        frame.setSize(950,650);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(new Notes());

        frame.setVisible(true);

    }
}