import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ToDoList extends JFrame implements ActionListener {

    JTextField taskField;
    JButton addBtn, deleteBtn, clearBtn;
    DefaultListModel<String> model;
    JList<String> taskList;

    public ToDoList() {

        setTitle("To-Do List");
        setSize(500,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(245,248,255));

        JLabel title = new JLabel("My To-Do List");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(30,80,180));
        title.setBounds(130,20,250,40);
        add(title);

        JLabel subtitle = new JLabel("Stay Organized & Productive");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitle.setBounds(140,60,250,20);
        add(subtitle);

        taskField = new JTextField();
        taskField.setBounds(30,110,300,40);
        taskField.setFont(new Font("Segoe UI", Font.PLAIN,18));
        add(taskField);

        addBtn = new JButton("Add");
        addBtn.setBounds(350,110,100,40);
        addBtn.setBackground(new Color(52,152,219));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Segoe UI",Font.BOLD,16));
        add(addBtn);

        model = new DefaultListModel<>();

        taskList = new JList<>(model);
        taskList.setFont(new Font("Segoe UI",Font.PLAIN,18));
        taskList.setSelectionBackground(new Color(52,152,219));

        JScrollPane scroll = new JScrollPane(taskList);
        scroll.setBounds(30,180,420,280);
        add(scroll);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(60,490,150,45);
        deleteBtn.setBackground(new Color(231,76,60));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFont(new Font("Segoe UI",Font.BOLD,16));
        add(deleteBtn);

        clearBtn = new JButton("Clear All");
        clearBtn.setBounds(260,490,150,45);
        clearBtn.setBackground(new Color(46,204,113));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Segoe UI",Font.BOLD,16));
        add(clearBtn);

        addBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        addHover(addBtn,new Color(41,128,185),new Color(52,152,219));
        addHover(deleteBtn,new Color(192,57,43),new Color(231,76,60));
        addHover(clearBtn,new Color(39,174,96),new Color(46,204,113));

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==addBtn){

            String task = taskField.getText().trim();

            if(task.equals("")){
                JOptionPane.showMessageDialog(this,"Please enter a task.");
            }
            else{
                model.addElement("• " + task);
                taskField.setText("");
            }
        }

        if(e.getSource()==deleteBtn){

            int index = taskList.getSelectedIndex();

            if(index!=-1)
                model.remove(index);
            else
                JOptionPane.showMessageDialog(this,"Select a task first.");
        }

        if(e.getSource()==clearBtn){

            int option = JOptionPane.showConfirmDialog(this,
                    "Clear all tasks?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION);

            if(option==JOptionPane.YES_OPTION)
                model.clear();
        }

    }

    void addHover(JButton button, Color hover, Color normal){

        button.addMouseListener(new MouseAdapter(){

            public void mouseEntered(MouseEvent e){
                button.setBackground(hover);
            }

            public void mouseExited(MouseEvent e){
                button.setBackground(normal);
            }

        });

    }

    public static void main(String args[]) {

        new ToDoList();

    }

}