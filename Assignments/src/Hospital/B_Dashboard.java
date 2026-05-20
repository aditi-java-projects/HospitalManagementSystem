package Hospital;

import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class B_Dashboard extends JFrame implements ActionListener {

    JButton addPatient, viewPatient;

    B_Dashboard() {

        setTitle("Dashboard");
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Hospital Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBounds(90,30,200,30);
        add(heading);

        addPatient = new JButton("Add Patient");
        addPatient.setBounds(100,100,150,30);
        addPatient.addActionListener(this);
        add(addPatient);

        viewPatient = new JButton("View Patients");
        viewPatient.setBounds(100,160,150,30);
        viewPatient.addActionListener(this);
        add(viewPatient);

        setSize(400,350);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addPatient) {

            new C_AddPatient();

        } else {

            new D_ViewPatient();

        }
    }
}
