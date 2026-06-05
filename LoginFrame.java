import javax.swing.*;
import java.awt.*;
import java.io.*;

public class LoginFrame extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public LoginFrame() {
        setTitle("Login");
        setSize(300,200);
        setLayout(new GridLayout(4,2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        add(loginBtn);
        add(registerBtn);

        loginBtn.addActionListener(e -> login());
        registerBtn.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        setVisible(true);
    }

    private void login() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        try {
            BufferedReader br = new BufferedReader(new FileReader("users.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(user) && data[1].equals(pass)) {
                    JOptionPane.showMessageDialog(this,"Login Success");
                    new StudentFrame();
                    dispose();
                    br.close();
                    return;
                }
            }
            br.close();
            JOptionPane.showMessageDialog(this,"Invalid Login");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
