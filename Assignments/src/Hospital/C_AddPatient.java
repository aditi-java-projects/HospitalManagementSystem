package Hospital;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.io.*;

public class C_AddPatient extends JFrame implements ActionListener {
    JTextField nameField, ageField, diseaseField;
    JButton save;

    C_AddPatient() {

        setTitle("Add Patient");
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Add Patient");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBounds(120,10,200,30);
        add(heading);

        JLabel name = new JLabel("Name:");
        name.setBounds(50,60,100,30);
        add(name);

        nameField = new JTextField();
        nameField.setBounds(150,60,150,30);
        add(nameField);

        JLabel age = new JLabel("Age:");
        age.setBounds(50,110,100,30);
        add(age);

        ageField = new JTextField();
        ageField.setBounds(150,110,150,30);
        add(ageField);

        JLabel disease = new JLabel("Disease:");
        disease.setBounds(50,160,100,30);
        add(disease);

        diseaseField = new JTextField();
        diseaseField.setBounds(150,160,150,30);
        add(diseaseField);

        save = new JButton("Save");
        save.setBounds(120,240,100,30);
        save.addActionListener(this);
        add(save);

        setSize(400,350);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            FileWriter fw = new FileWriter("patients.txt", true);

            fw.write(
                    nameField.getText() + ", " +
                            ageField.getText() + ", " +
                            diseaseField.getText() + "\n"
            );

            fw.close();

            JOptionPane.showMessageDialog(this, "Patient Saved Successfully");

            nameField.setText("");
            ageField.setText("");
            diseaseField.setText("");

        } catch(Exception ex) {

            System.out.println(ex);

        }
    }
}
