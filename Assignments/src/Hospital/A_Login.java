package Hospital;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class A_Login extends JFrame implements ActionListener {


        JTextField user;
        JPasswordField pass;
        JButton login;

        A_Login() {

            setTitle("Hospital Management System");
            getContentPane().setBackground(Color.WHITE);

            JLabel heading = new JLabel("Hospital Management System");
            heading.setFont(new Font("Arial", Font.BOLD, 20));
            heading.setBounds(60,20,300,30);
            add(heading);

            JLabel username = new JLabel("Username:");
            username.setBounds(50,80,100,30);
            add(username);

            user = new JTextField();
            user.setBounds(150,80,150,30);
            add(user);

            JLabel password = new JLabel("Password:");
            password.setBounds(50,130,100,30);
            add(password);

            pass = new JPasswordField();
            pass.setBounds(150,130,150,30);
            add(pass);

            login = new JButton("Login");
            login.setBounds(120,200,100,30);
            login.addActionListener(this);
            add(login);

            setSize(400,350);
            setLayout(null);
            setVisible(true);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }

        public void actionPerformed(ActionEvent e) {

            String username = user.getText();
            String password = pass.getText();

            if(username.equals("admin") && password.equals("1234")) {

                new B_Dashboard();
                setVisible(false);

            } else {

                JOptionPane.showMessageDialog(this, "Invalid Login");

            }
        }

        public static void main(String[] args) {

            new A_Login();
        }
}

