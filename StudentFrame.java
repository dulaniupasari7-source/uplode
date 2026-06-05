import javax.swing.*;

public class StudentFrame extends JFrame {

    JTextField idField, nameField, courseField;
    JTextArea displayArea;

    public StudentFrame() {
        setTitle("Student Management");
        setSize(500,400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("ID:");
        l1.setBounds(20,20,100,25);
        add(l1);

        idField = new JTextField();
        idField.setBounds(120,20,150,25);
        add(idField);

        JLabel l2 = new JLabel("Name:");
        l2.setBounds(20,60,100,25);
        add(l2);

        nameField = new JTextField();
        nameField.setBounds(120,60,150,25);
        add(nameField);

        JLabel l3 = new JLabel("Course:");
        l3.setBounds(20,100,100,25);
        add(l3);

        courseField = new JTextField();
        courseField.setBounds(120,100,150,25);
        add(courseField);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(20,140,80,25);
        add(addBtn);

        JButton viewBtn = new JButton("View");
        viewBtn.setBounds(120,140,80,25);
        add(viewBtn);

        displayArea = new JTextArea();
        displayArea.setBounds(20,180,440,150);
        add(displayArea);

        addBtn.addActionListener(e -> addStudent());
        viewBtn.addActionListener(e -> viewStudents());

        setVisible(true);
    }

    private void addStudent() {
        Student s = new Student(
                idField.getText(),
                nameField.getText(),
                courseField.getText()
        );
        StudentFileHandler.saveStudent(s);
        JOptionPane.showMessageDialog(this,"Student Added");
    }

    private void viewStudents() {
        displayArea.setText(StudentFileHandler.readStudents());
    }
}
