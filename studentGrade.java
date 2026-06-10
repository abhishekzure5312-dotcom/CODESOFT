import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class studentGrade implements ActionListener{
    JFrame f = new JFrame("Student Grade Calculator");
    JLabel l = new JLabel("Student Grade Calculator");
    JLabel l1 = new JLabel("Subject 1 Marks :");
    JLabel l2 = new JLabel("Subject 2 Marks :");
    JLabel l3 = new JLabel("Subject 3 Marks :");
    JLabel l4 = new JLabel("Subject 4 Marks :");
    JLabel l5 = new JLabel("Subject 5 Marks :");
    JLabel l6 = new JLabel("Total Marks :");
    JLabel l7 = new JLabel("Average Marks :");
    JLabel l8 = new JLabel("Grade :");

    JTextField sub1 = new JTextField();
    JTextField sub2 = new JTextField();
    JTextField sub3 = new JTextField();
    JTextField sub4 = new JTextField();
    JTextField sub5 = new JTextField();
    JTextField marks = new JTextField();
    JTextField avg = new JTextField();
    JTextField grade = new JTextField();

    JButton btn = new JButton("Calculate");

    studentGrade(){
        Container c = f.getContentPane();
        f.setSize(500, 500);
        f.setLayout(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l.setBounds(150, 10, 200, 30);
        f.add(l);

        l1.setBounds(100, 40, 100, 30);
        f.add(l1);
        sub1.setBounds(220, 40, 200, 40);
        f.add(sub1);

        l2.setBounds(100, 90, 100, 30);
        f.add(l2);
        sub2.setBounds(220, 90, 200, 40);
        f.add(sub2);

        l3.setBounds(100, 140, 100, 30);
        f.add(l3);
        sub3.setBounds(220, 140, 200, 40);
        f.add(sub3);

        l4.setBounds(100, 190, 100, 30);
        f.add(l4);
        sub4.setBounds(220, 190, 200, 40);
        f.add(sub4);

        l5.setBounds(100, 240, 100, 30);
        f.add(l5);
        sub5.setBounds(220, 240, 200, 40);
        f.add(sub5);

        btn.setBounds(175, 300, 150, 40);
        f.add(btn);
        btn.addActionListener(this);

        l6.setBounds(30, 375, 75, 30);
        f.add(l6);

        l7.setBounds(175, 375, 100, 30);
        f.add(l7);

        l8.setBounds(350, 375, 75, 30);
        f.add(l8);

        marks.setBounds(110, 375, 40, 30);
        marks.setEditable(false);
        f.add(marks);

        avg.setBounds(280, 375, 50, 30);
        avg.setEditable(false);
        f.add(avg);

        grade.setBounds(400, 375, 50, 30);
        grade.setEditable(false);
        f.add(grade);

    }
    public void actionPerformed(ActionEvent e){
        if(sub1.getText().isEmpty() || 
            sub2.getText().isEmpty() || 
            sub3.getText().isEmpty() || 
            sub4.getText().isEmpty() || 
            sub5.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(f, "Please Fill All subjects Mark", 
                                            "Alert", JOptionPane.WARNING_MESSAGE);
        }
        else
        {
            int S1 = Integer.parseInt(sub1.getText());
            int S2 = Integer.parseInt(sub2.getText());
            int S3 = Integer.parseInt(sub3.getText());
            int S4 = Integer.parseInt(sub4.getText());
            int S5 = Integer.parseInt(sub5.getText());

            int total = S1+S2+S3+S4+S5;

            double average = total / 5.0;

            String grd;
            
            if(average > 90){
                grd = "A";
            }else if (average > 70) {
                grd = "B";
            }else if (average > 50) {
                grd = "C";
            }else if(average > 35){
                grd = "D";
            }else{
                grd = "Fail";
            }

            marks.setText(" " + total + "");
            avg.setText(" " + average + "");
            grade.setText(" " + grd + "");

        }
    }
    
}
class studentGradeCal{
    public static void main(String[] args)
    {
        new studentGrade();
    }
}