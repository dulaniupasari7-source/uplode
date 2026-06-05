import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;

public class RegisterFrame extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public RegisterFrame() {
        setTitle("Register");
        setSize(300,200);
        setLayout(new GridLayout(3,2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("New Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("New Password:"));
        passField = new JPasswordField();
        add(passField);

        JButton registerBtn = new JButton("Register");
        add(registerBtn);

        registerBtn.addActionListener(e -> registerUser());

        setVisible(true);
    }

    private void registerUser() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Fields cannot be empty");
            return;
        }

        try {
            FileWriter fw = new FileWriter("users.txt", true);
            fw.write(user + "," + pass + "\n");
            fw.close();

            JOptionPane.showMessageDialog(this,"Registration Successful");
            new LoginFrame();
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
