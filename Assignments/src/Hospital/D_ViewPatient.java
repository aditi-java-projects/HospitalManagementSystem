package Hospital;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class D_ViewPatient extends JFrame {
    JTextArea area;

    D_ViewPatient() {

        setTitle("Patient Records");
        getContentPane().setBackground(Color.WHITE);

        area = new JTextArea();

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader("patients.txt"));

            String line;

            while((line = br.readLine()) != null) {

                area.append(line + "\n");

            }

            br.close();

        } catch(Exception e) {

            System.out.println(e);

        }

        add(area);

        setSize(400,350);
        setVisible(true);
    }
}
