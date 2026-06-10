import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;

public class NumberGame implements ActionListener
{
    Random random = new Random();
    int number = random.nextInt(100) + 1;
    int attempt = 5;
    int score = 0;

    JFrame f=new JFrame("Number Guess Game");
    JLabel l1 = new JLabel("Enter The Number");
    JLabel l2 = new JLabel("Attempt Left : 5");
    JLabel l3 = new JLabel("Score : 0 ");
    JTextField t1 = new JTextField();
    JButton b1 = new JButton("Guess");

    NumberGame(){
        Container c = f.getContentPane();
        f.setSize(500,400);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

        l1.setBounds(175, 50, 200, 30);
        f.add(l1);

        t1.setBounds(130, 80, 200, 40);
        f.add(t1);

        b1.setBounds(150, 140, 150, 40);
        f.add(b1);
        b1.addActionListener(this);

        l2.setBounds(100, 300, 100, 30);
        f.add(l2);

        l3.setBounds(300, 300, 100, 30);
        f.add(l3);
    }

    public void actionPerformed(ActionEvent e){
        int guess = Integer.parseInt(t1.getText());
        attempt --;

        if(guess == number)
        {
            score = score + attempt + 1;
            int choice = JOptionPane.showConfirmDialog(f, "Play Again ?");

            if(choice == 0)
            {
                number = random.nextInt(100) + 1;
                attempt = 5;
            }
            else
            {
                System.exit(0);
            }
        }
        else if(guess > number)
        {
            JOptionPane.showMessageDialog(f, "Too High");
        }
        else
        {
            JOptionPane.showMessageDialog(f, "Too Low");
        }

        if(attempt == 0)
        {
            JOptionPane.showMessageDialog(f, "Game Over!! \n The Number was : "+number);

            int choice = JOptionPane.showConfirmDialog(f, "Play Again ?");
            if(choice == 0)
            {
                number = random.nextInt(100) + 1;
                attempt = 5;
            }
            else{
                System.exit(0);
            }
        }
        l2.setText("Attempt Left :"+attempt);
        l3.setText("Score :"+score);
        t1.setText("");
    }

}
class NumberGuessing
{
    public static void main(String[] args) {
        new NumberGame();
    }
}